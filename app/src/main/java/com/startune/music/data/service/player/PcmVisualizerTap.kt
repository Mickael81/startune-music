package com.startune.music.data.service.player

import androidx.media3.common.C
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.audio.TeeAudioProcessor
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.concurrent.LinkedBlockingQueue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.apache.commons.math3.transform.DftNormalization
import org.apache.commons.math3.transform.FastFourierTransformer
import org.apache.commons.math3.transform.TransformType
import timber.log.Timber
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.log2
import kotlin.math.pow

/**
 * Maps one magnitude per FFT bin to one magnitude per frequency band, 0..1.
 *
 * One continuous log-frequency spectrum, not separate bass, mid and treble
 * bands: the band edges are log-spaced from 20 Hz to the top of hearing
 * (20 kHz, or Nyquist when the sample rate is lower), and each band is the
 * exact mean of the magnitude spectrum over its range. The spectrum between
 * bins is the straight line in log-frequency joining neighbouring bins, so a
 * tone between two bins still lands on the bands around it, and no band is
 * ever empty just because its range holds no whole bin.
 *
 * Two perceptual corrections, both applied here in the signal pipeline, never
 * in the renderer:
 *
 * Treble tilt: music spectra fall with frequency, so a flat display would
 * leave the high bands nearly empty. Each band above 1 kHz is lifted by
 * 3 dB per octave from its geometric centre frequency, capped at +12 dB,
 * which roughly flattens a typical falling music spectrum without ever
 * amplifying high-frequency noise by more than the cap. Bass and lower mids
 * are untouched. No per-band auto-gain is used anywhere.
 *
 * Decibel scale: the band mean is mapped onto 0..1 with a -72 dB floor, so a
 * full-scale tone reads 1, a tone 20 dB down reads about 0.72, and a tone
 * 40 dB down still reads about 0.44. The log scale itself is the dynamic
 * range compression; no extra curve is applied, because one would shrink the
 * visible difference between loud and quiet passages.
 *
 * The caller mirrors these unique bands into the visual bars; this function
 * only ever computes each band once.
 */
fun magnitudesToBarMagnitudes(
    binMagnitudes: FloatArray,
    bandCount: Int,
    sampleRateHz: Int,
    fftSize: Int
): FloatArray {
    if (bandCount <= 0) return FloatArray(0)
    val bins = binMagnitudes.size
    if (bins <= 1) return FloatArray(bandCount)
    val binHz = sampleRateHz.toDouble() / fftSize
    val topHz = minOf(TOP_HZ, sampleRateHz / 2.0)
    if (binHz <= 0.0 || topHz <= MIN_HZ) return FloatArray(bandCount)
    // Log-frequency of each bin; bin 0 is DC and never used.
    val logBin = DoubleArray(bins) { k -> if (k == 0) Double.NaN else ln(k * binHz) }
    val logMin = ln(MIN_HZ)
    val step = (ln(topHz) - logMin) / bandCount
    val out = FloatArray(bandCount)
    // Bins are visited once, in order, across all bands.
    var bin = 1
    for (i in 0 until bandCount) {
        val u0 = logMin + i * step
        val u1 = u0 + step
        while (bin < bins && logBin[bin] <= u0) bin++
        // Exact trapezoid integration of the interpolated spectrum over
        // [u0, u1]: a narrow tone is never missed, and a band with no whole
        // bin inside still reads the spectrum passing through it.
        var area = 0.0
        var prevU = u0
        var prevG = magnitudeAt(u0, binMagnitudes, logBin)
        var inner = bin
        while (inner < bins && logBin[inner] < u1) {
            val g = binMagnitudes[inner].toDouble()
            area += 0.5 * (prevG + g) * (logBin[inner] - prevU)
            prevU = logBin[inner]
            prevG = g
            inner++
        }
        val endG = magnitudeAt(u1, binMagnitudes, logBin)
        area += 0.5 * (prevG + endG) * (u1 - prevU)
        out[i] = dbToUnit(tiltedMean(area / step, u0, u1))
    }
    return out
}

/** Band mean with the treble tilt applied: +3 dB per octave above 1 kHz, capped at +12 dB. */
private fun tiltedMean(meanMagnitude: Double, u0: Double, u1: Double): Double {
    val centreHz = exp((u0 + u1) / 2.0)
    if (centreHz <= TILT_START_HZ) return meanMagnitude
    val tiltDb = minOf(TILT_DB_PER_OCTAVE * log2(centreHz / TILT_START_HZ), TILT_CAP_DB)
    return meanMagnitude * 10.0.pow(tiltDb / 20.0)
}

/**
 * Mirrors unique log-frequency bands into visual bars, centre-out: the
 * lowest band sits at the centre (bars 23 and 24 of 48) and the highest band
 * at both outer edges (bars 0 and 47), so both sides show the same values
 * for the same band. No FFT work happens here; the bands are computed once.
 */
fun mirrorBands(uniqueBands: FloatArray): FloatArray {
    val visualCount = uniqueBands.size * 2
    val out = FloatArray(visualCount)
    for (i in 0 until visualCount) {
        out[i] = uniqueBands[uniqueBands.size - 1 - minOf(i, visualCount - 1 - i)]
    }
    return out
}

/** Magnitude of the log-frequency-interpolated spectrum at log-frequency [u]. */
private fun magnitudeAt(u: Double, binMagnitudes: FloatArray, logBin: DoubleArray): Double {
    val last = binMagnitudes.size - 1
    if (u <= logBin[1]) return binMagnitudes[1].toDouble()
    if (u >= logBin[last]) return binMagnitudes[last].toDouble()
    var lo = 1
    var hi = last
    while (hi - lo > 1) {
        val mid = (lo + hi) / 2
        if (logBin[mid] <= u) lo = mid else hi = mid
    }
    val t = (u - logBin[lo]) / (logBin[hi] - logBin[lo])
    return binMagnitudes[lo] * (1.0 - t) + binMagnitudes[hi] * t
}

/** Decibel compression onto 0..1: 0 dB reads 1, [DB_FLOOR] dB and below read 0. */
private fun dbToUnit(meanMagnitude: Double): Float {
    val db = 20.0 * log10(meanMagnitude + 1e-6)
    return ((db - DB_FLOOR) / -DB_FLOOR).toFloat().coerceIn(0f, 1f)
}

private const val MIN_HZ = 20.0
private const val TOP_HZ = 20_000.0
private const val DB_FLOOR = -72.0
private const val TILT_START_HZ = 1000.0
private const val TILT_DB_PER_OCTAVE = 3.0
private const val TILT_CAP_DB = 12.0

/**
 * Reads the player's own audio stream and turns it into bar magnitudes for
 * the full player visualizer.
 *
 * ExoPlayer hands the decoded PCM to a [TeeAudioProcessor] in the audio sink;
 * this tap is the tee's sink. It copies each buffer off the audio thread, runs
 * an FFT on a worker thread, and publishes one magnitude per bar. It never
 * touches the system visualizer effect, so it works on devices whose effect
 * engine refuses the audio session.
 *
 * The FFT comes from Apache Commons Math (pure Java, vendored in app/libs
 * because the release builds run offline). JTransforms was dropped: its
 * JLargeArrays dependency uses sun.misc.Cleaner, a JDK class Android does
 * not have, so R8 fails the release build on it.
 *
 * The FFT is 4096 samples: at 48 kHz a bin is 11.7 Hz wide, so the lowest
 * log bands are fed by real bins instead of one shared bin, and the low end
 * keeps its shape instead of rendering as one flat block. The window is
 * 85 ms of audio; the emit throttle still caps output at one frame per
 * 50 ms, so the display lags the audio by at most one window.
 *
 * The published bars are a centre-out mirror of 24 unique log bands: the
 * lowest band sits at the centre of the strip and the highest at both outer
 * edges, so the two halves always match. The bands are computed once per
 * window; mirroring only reorders them.
 */
@androidx.annotation.OptIn(UnstableApi::class)
class PcmVisualizerTap(
    private val barCount: Int = 48,
    private val fftSize: Int = 4096
) : TeeAudioProcessor.AudioBufferSink {

    init {
        require(barCount % 2 == 0) { "barCount must be even to mirror" }
    }

    // Unique log bands; the visual bars are these mirrored centre-out.
    private val uniqueBandCount = barCount / 2

    private val _barMagnitudes = MutableStateFlow(FloatArray(barCount))
    val barMagnitudes: StateFlow<FloatArray> = _barMagnitudes.asStateFlow()

    private val fft = FastFourierTransformer(DftNormalization.STANDARD)
    private val hannWindow = DoubleArray(fftSize) { n ->
        0.5 * (1 - cos(2 * Math.PI * n.toDouble() / (fftSize - 1).toDouble()))
    }

    @Volatile private var sampleRateHz: Int = 48000
    @Volatile private var channelCount: Int = 0
    @Volatile private var encoding: Int = 0

    private data class QueuedChunk(val bytes: ByteArray, val channels: Int, val encoding: Int)

    private val queue = LinkedBlockingQueue<QueuedChunk>(8)
    private val samples = FloatArray(fftSize * 2)
    private var sampleCount = 0
    private var lastEmitMs = 0L
    private var lastEmitted: FloatArray? = null
    @Volatile private var released = false

    private val worker = Thread({
        try {
            while (!released) {
                process(queue.take())
            }
        } catch (_: InterruptedException) {
            // Released while waiting for the next chunk.
        } catch (e: Exception) {
            Timber.tag("PcmVisualizerTap").w(e, "Visualizer worker stopped")
        }
    }, "pcm-visualizer").apply {
        isDaemon = true
        start()
    }

    override fun flush(sampleRateHz: Int, channelCount: Int, encoding: Int) {
        this.sampleRateHz = sampleRateHz
        this.channelCount = channelCount
        this.encoding = encoding
        queue.clear()
        synchronized(samples) { sampleCount = 0 }
    }

    override fun handleBuffer(buffer: ByteBuffer) {
        if (released) return
        val channels = channelCount
        val enc = encoding
        if (channels <= 0 || (enc != C.ENCODING_PCM_16BIT && enc != C.ENCODING_PCM_FLOAT)) return
        // Read through a duplicate so the original buffer's position, which
        // the tee still hands downstream, is never moved.
        val copy = buffer.duplicate()
        val bytes = ByteArray(copy.remaining())
        copy.get(bytes)
        // Never block the audio thread: drop the chunk when the worker is behind.
        queue.offer(QueuedChunk(bytes, channels, enc))
    }

    fun release() {
        released = true
        worker.interrupt()
        queue.clear()
    }

    /**
     * Turns one window of mono samples into bar magnitudes: Hann window, FFT,
     * then the continuous log-frequency mapping, mirrored centre-out.
     * Pure and deterministic, so the unit tests cover the whole pipeline
     * through this function.
     */
    fun windowToBarMagnitudes(window: FloatArray): FloatArray {
        require(window.size == fftSize) { "window must hold $fftSize samples" }
        val data = DoubleArray(fftSize) { i -> window[i].toDouble() * hannWindow[i] }
        val spectrum = fft.transform(data, TransformType.FORWARD)
        val bins = FloatArray(fftSize / 2 + 1)
        // A bin-centre sine of amplitude A comes out of the Hann-windowed FFT
        // at about A * fftSize / 4, so dividing by that gives back A.
        val scale = 1f / (fftSize / 4f)
        for (k in 0..fftSize / 2) {
            bins[k] = spectrum[k].abs().toFloat() * scale
        }
        val unique = magnitudesToBarMagnitudes(bins, uniqueBandCount, sampleRateHz, fftSize)
        return mirrorBands(unique)
    }

    private fun process(chunk: QueuedChunk) {
        val mono = toMonoFloats(chunk) ?: return
        val windows = ArrayList<FloatArray>(2)
        synchronized(samples) {
            var offset = 0
            while (offset < mono.size) {
                val take = minOf(samples.size - sampleCount, mono.size - offset)
                mono.copyInto(samples, sampleCount, offset, offset + take)
                sampleCount += take
                offset += take
                if (sampleCount >= fftSize) {
                    windows += samples.copyOfRange(0, fftSize)
                    samples.copyInto(samples, 0, fftSize, sampleCount)
                    sampleCount -= fftSize
                }
            }
        }
        for (frame in windows) {
            val bars = windowToBarMagnitudes(frame)
            val now = System.currentTimeMillis()
            if (now - lastEmitMs >= EMIT_INTERVAL_MS) {
                lastEmitMs = now
                // Skip redundant emissions: during silence the bars are
                // identical every window, and re-emitting them would only
                // recompose the player for nothing.
                if (lastEmitted?.contentEquals(bars) != true) {
                    lastEmitted = bars
                    _barMagnitudes.value = bars
                }
            }
        }
    }

    private fun toMonoFloats(chunk: QueuedChunk): FloatArray? {
        val channels = chunk.channels
        if (channels <= 0) return null
        return when (chunk.encoding) {
            C.ENCODING_PCM_16BIT -> {
                if (chunk.bytes.size % 2 != 0) return null
                val frames = chunk.bytes.size / (2 * channels)
                if (frames <= 0) return null
                val buffer = ByteBuffer.wrap(chunk.bytes).order(ByteOrder.LITTLE_ENDIAN)
                FloatArray(frames) {
                    var sum = 0f
                    for (c in 0 until channels) {
                        sum += buffer.short / 32768f
                    }
                    sum / channels
                }
            }
            C.ENCODING_PCM_FLOAT -> {
                if (chunk.bytes.size % 4 != 0) return null
                val frames = chunk.bytes.size / (4 * channels)
                if (frames <= 0) return null
                val buffer = ByteBuffer.wrap(chunk.bytes).order(ByteOrder.LITTLE_ENDIAN)
                FloatArray(frames) {
                    var sum = 0f
                    for (c in 0 until channels) {
                        sum += buffer.float
                    }
                    sum / channels
                }
            }
            else -> null
        }
    }

    private companion object {
        const val EMIT_INTERVAL_MS = 50L
    }
}
