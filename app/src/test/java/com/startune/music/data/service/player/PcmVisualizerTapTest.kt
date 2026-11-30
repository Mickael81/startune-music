package com.startune.music.data.service.player

import androidx.media3.common.C
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.PI
import kotlin.math.sin
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class PcmVisualizerTapTest {

    @Test
    fun `empty bins map to flat bars`() {
        val result = magnitudesToBarMagnitudes(FloatArray(2049), 24, 48000, 4096)

        assertEquals(24, result.size)
        result.forEach { magnitude -> assertEquals(0f, magnitude, 0.001f) }
    }

    @Test
    fun `a spike lands in its log-scaled band`() {
        // 2049 bins at 48 kHz; bin 256 is 3 kHz and sits in band 17 of 24.
        val bins = FloatArray(2049)
        bins[256] = 1f

        val result = magnitudesToBarMagnitudes(bins, 24, 48000, 4096)

        assertEquals(17, result.indices.maxByOrNull { result[it] })
        assertEquals(0.549f, result[17], 0.01f)
        assertEquals(0f, result[16], 0.001f)
        assertEquals(0f, result[18], 0.001f)
        assertEquals(0f, result[0], 0.001f)
        assertEquals(0f, result[23], 0.001f)
    }

    @Test
    fun `quiet bins are lifted by decibel compression`() {
        // Bin 100 is 1171.9 Hz and sits in band 14 of 24; 0.5 reads 0.527
        // on the decibel scale instead of collapsing toward silence.
        val bins = FloatArray(2049)
        bins[100] = 0.5f

        val result = magnitudesToBarMagnitudes(bins, 24, 48000, 4096)

        assertEquals(14, result.indices.maxByOrNull { result[it] })
        assertEquals(0.527f, result[14], 0.01f)
    }

    @Test
    fun `band count is respected`() {
        assertEquals(8, magnitudesToBarMagnitudes(FloatArray(2049), 8, 48000, 4096).size)
        assertEquals(0, magnitudesToBarMagnitudes(FloatArray(2049), 0, 48000, 4096).size)
    }

    @Test
    fun `a flat spectrum slopes up toward the treble from the tilt`() {
        // Every bin at 0.02 (-34 dB). The low bands read about 0.53 on the
        // -72 dB floor; the top band is lifted by the capped +12 dB tilt
        // and reads about 0.69. The tilt is a slope, not a levelling.
        val bins = FloatArray(2049) { 0.02f }

        val result = magnitudesToBarMagnitudes(bins, 24, 48000, 4096)

        assertEquals(0.528f, result[0], 0.02f)
        assertEquals(0.695f, result[23], 0.02f)
        assertTrue(result[23] > result[0])
    }

    @Test
    fun `bands mirror centre-out`() {
        val unique = FloatArray(24) { it.toFloat() }

        val result = mirrorBands(unique)

        assertEquals(48, result.size)
        // Lowest band at the centre, highest band at both outer edges.
        assertEquals(0f, result[23], 0.001f)
        assertEquals(0f, result[24], 0.001f)
        assertEquals(23f, result[0], 0.001f)
        assertEquals(23f, result[47], 0.001f)
        for (i in 0 until 48) {
            assertEquals(result[i], result[47 - i], 0.001f)
        }
    }

    @Test
    fun `a bin-centre sine lands in its log-scaled bar`() {
        val tap = PcmVisualizerTap()
        try {
            // Bin 40 of 2048 at 48 kHz is 468.75 Hz and sits in band 10 of
            // 24, which mirrors to visual bars 13 and 34 of 48.
            val window = sineWindow(468.75, 0.8f)
            val result = tap.windowToBarMagnitudes(window)

            assertEquals(48, result.size)
            assertEquals(13, result.indices.maxByOrNull { result[it] })
            assertEquals(0.722f, result[13], 0.05f)
            // A Hann-windowed tone spreads over a few bins, so the
            // neighbouring band sits below the peak but well above silence,
            // and the spectrum falls off smoothly on the other side.
            assertTrue(result[12] < result[13])
            assertTrue(result[12] > 0.3f)
            assertTrue(result[14] < result[13])
            // The mirror twin reads exactly the same value, and the centre
            // (the 20 Hz band) stays silent for a mid tone.
            assertEquals(result[13], result[34], 0.001f)
            assertEquals(0f, result[23], 0.001f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `a higher sine lands closer to the edge`() {
        val tap = PcmVisualizerTap()
        try {
            // 1 kHz sits around bin 85, which is band 13 of 24, mirroring
            // to visual bars 10 and 37 of 48.
            val window = sineWindow(1000.0, 0.8f)
            val result = tap.windowToBarMagnitudes(window)

            val peakBar = result.indices.maxByOrNull { result[it] }
            assertEquals(10, peakBar)
            assertTrue(result[peakBar!!] > 0.5f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `each decade up moves the peak by the same number of bars`() {
        val tap = PcmVisualizerTap()
        try {
            // One continuous log spectrum: a decade is the same distance
            // anywhere on it, 8 unique bands of 24 across 20 Hz to 20 kHz,
            // which is 8 visual bars toward the edge on the mirrored strip.
            val peaks = listOf(100.0, 1000.0, 10000.0).map { frequency ->
                val result = tap.windowToBarMagnitudes(sineWindow(frequency, 0.8f))
                result.indices.maxByOrNull { result[it] }!!
            }

            assertEquals(18, peaks[0])
            assertEquals(10, peaks[1])
            assertEquals(2, peaks[2])
            assertEquals(8, peaks[0] - peaks[1])
            assertEquals(8, peaks[1] - peaks[2])
        } finally {
            tap.release()
        }
    }

    @Test
    fun `a quiet sine stays visible`() {
        val tap = PcmVisualizerTap()
        try {
            // A 0.05-amplitude tone still reads about 0.39; the wider
            // 24-band grouping dilutes a pure tone more than the old
            // 48-bar mapping did, and the -72 dB floor gives part of it back.
            val window = sineWindow(468.75, 0.05f)
            val result = tap.windowToBarMagnitudes(window)

            assertEquals(13, result.indices.maxByOrNull { result[it] })
            assertEquals(0.387f, result[13], 0.05f)
            assertTrue(result[13] > 0.3f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `the treble tilt lifts high tones`() {
        val tap = PcmVisualizerTap()
        try {
            // 10 kHz sits in band 21 of 24, whose centre is near 9.7 kHz,
            // so the tilt adds about +9.9 dB: a 0.8-amplitude tone reads
            // 0.536 instead of about 0.40 without it.
            val loud = tap.windowToBarMagnitudes(sineWindow(10000.0, 0.8f))
            assertEquals(2, loud.indices.maxByOrNull { loud[it] })
            assertEquals(0.536f, loud[2], 0.05f)
            // A quiet high tone stays visible too.
            val quiet = tap.windowToBarMagnitudes(sineWindow(10000.0, 0.05f))
            assertEquals(2, quiet.indices.maxByOrNull { quiet[it] })
            assertEquals(0.202f, quiet[2], 0.05f)
            assertTrue(quiet[2] > 0.15f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `the mapping follows the sample rate`() {
        val tap = PcmVisualizerTap()
        try {
            tap.flush(44100, 2, C.ENCODING_PCM_16BIT)
            val window = sineWindow(1000.0, 0.8f, sampleRateHz = 44100)
            val result = tap.windowToBarMagnitudes(window)

            val peakBar = result.indices.maxByOrNull { result[it] }
            assertEquals(10, peakBar)
            assertTrue(result[peakBar!!] > 0.5f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `silence maps to flat bars`() {
        val tap = PcmVisualizerTap()
        try {
            val result = tap.windowToBarMagnitudes(FloatArray(4096))

            result.forEach { magnitude -> assertEquals(0f, magnitude, 0.001f) }
        } finally {
            tap.release()
        }
    }

    @Test
    fun `the mirrored bars stay symmetrical`() {
        val tap = PcmVisualizerTap()
        try {
            val result = tap.windowToBarMagnitudes(sineWindow(440.0, 0.8f))

            for (i in 0 until 48) {
                assertEquals(result[i], result[47 - i], 0.001f)
            }
            assertEquals(result[23], result[24], 0.001f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `a bass-heavy mix stays centred`() {
        val tap = PcmVisualizerTap()
        try {
            // Strong 60 and 120 Hz, a 440 Hz mid, weak 5 and 10 kHz: the
            // tall bars sit in the centre half and the outer edges stay low,
            // so a bass-heavy track still looks bass-heavy on the mirror.
            val window = mixedWindow(
                listOf(
                    60.0 to 0.9f,
                    120.0 to 0.7f,
                    440.0 to 0.4f,
                    5000.0 to 0.15f,
                    10000.0 to 0.1f
                )
            )
            val result = tap.windowToBarMagnitudes(window)

            val centreMax = (12..35).maxOf { result[it] }
            val edgeMax = maxOf((0..5).maxOf { result[it] }, (42..47).maxOf { result[it] })
            assertTrue(centreMax > 0.8f)
            assertTrue(edgeMax < 0.5f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `pcm 16-bit buffers reach the flow as bar magnitudes`() = runBlocking {
        val tap = PcmVisualizerTap()
        try {
            tap.flush(48000, 2, C.ENCODING_PCM_16BIT)
            val mono = sineWindow(440.0, 0.8f, sampleRateHz = 48000, size = 48000)
            val bytes = ByteArray(mono.size * 4)
            val buffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
            for (sample in mono) {
                val value = (sample * 32767).toInt().toShort()
                buffer.putShort(value)
                buffer.putShort(value)
            }
            feedInChunks(tap, bytes, 8192)

            val emitted = withTimeout(5000) {
                tap.barMagnitudes.first { bars -> bars.any { it > 0.1f } }
            }
            assertTrue(emitted.max() > 0.1f)
        } finally {
            tap.release()
        }
    }

    @Test
    fun `pcm float buffers reach the flow as bar magnitudes`() = runBlocking {
        val tap = PcmVisualizerTap()
        try {
            tap.flush(48000, 2, C.ENCODING_PCM_FLOAT)
            val mono = sineWindow(440.0, 0.8f, sampleRateHz = 48000, size = 48000)
            val bytes = ByteArray(mono.size * 8)
            val buffer = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN)
            for (sample in mono) {
                buffer.putFloat(sample)
                buffer.putFloat(sample)
            }
            feedInChunks(tap, bytes, 8192)

            val emitted = withTimeout(5000) {
                tap.barMagnitudes.first { bars -> bars.any { it > 0.1f } }
            }
            assertTrue(emitted.max() > 0.1f)
        } finally {
            tap.release()
        }
    }

    private fun feedInChunks(tap: PcmVisualizerTap, bytes: ByteArray, chunkSize: Int) {
        var offset = 0
        while (offset < bytes.size) {
            val size = minOf(chunkSize, bytes.size - offset)
            tap.handleBuffer(ByteBuffer.wrap(bytes, offset, size).order(ByteOrder.LITTLE_ENDIAN))
            offset += size
        }
    }

    private fun sineWindow(
        frequencyHz: Double,
        amplitude: Float,
        sampleRateHz: Int = 48000,
        size: Int = 4096
    ): FloatArray = FloatArray(size) { n ->
        (amplitude * sin(2.0 * PI * frequencyHz * n / sampleRateHz)).toFloat()
    }

    private fun mixedWindow(
        components: List<Pair<Double, Float>>,
        sampleRateHz: Int = 48000,
        size: Int = 4096
    ): FloatArray {
        val out = FloatArray(size)
        for ((frequencyHz, amplitude) in components) {
            for (n in 0 until size) {
                out[n] += (amplitude * sin(2.0 * PI * frequencyHz * n / sampleRateHz)).toFloat()
            }
        }
        return out
    }
}
