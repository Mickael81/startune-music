package com.startune.music.presentation.components.player

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private const val VISUALIZER_BAR_COUNT = 48

// Temporal smoothing, per frame: bars rise fast toward a louder frame and
// fall gently toward a quieter one, so the strip follows the beat without
// flickering on single-frame spikes or sagging behind the music.
private const val ATTACK_FACTOR = 0.7f
private const val RELEASE_FACTOR = 0.18f

/**
 * Real audio bars for the full player, drawn as a strip the content sits on
 * top of. The magnitudes come from the player's own audio stream (the
 * PcmVisualizerTap in the player engine), so no microphone or record
 * permission is involved.
 *
 * This composable only draws: it smooths each incoming frame (fast attack,
 * slow release) and lets the bars fall flat instead of freezing when the
 * music stops.
 */
@Composable
fun AudioVisualizerBars(
    magnitudes: FloatArray,
    isPlaying: Boolean,
    barColor: Color,
    modifier: Modifier = Modifier,
    barCount: Int = VISUALIZER_BAR_COUNT
) {
    var displayMagnitudes by remember { mutableStateOf(FloatArray(barCount)) }
    val smoothed = remember(barCount) { FloatArray(barCount) }

    LaunchedEffect(magnitudes) {
        for (i in 0 until barCount) {
            val fresh = magnitudes.getOrElse(i) { 0f }
            // Separate attack and release: bars jump with the beat
            // and fall gently instead of flickering.
            val factor = if (fresh > smoothed[i]) ATTACK_FACTOR else RELEASE_FACTOR
            smoothed[i] += (fresh - smoothed[i]) * factor
        }
        displayMagnitudes = smoothed.copyOf()
    }

    LaunchedEffect(isPlaying) {
        if (!isPlaying) {
            smoothed.fill(0f)
            displayMagnitudes = FloatArray(barCount)
        }
    }

    Canvas(modifier = modifier) {
        if (displayMagnitudes.all { it <= 0f }) return@Canvas
        val gapPx = 3.dp.toPx()
        val barWidthPx = ((size.width - gapPx * (barCount - 1)) / barCount).coerceAtLeast(0f)
        val minHeightPx = 2.dp.toPx()
        val radius = CornerRadius(barWidthPx / 2f, barWidthPx / 2f)
        displayMagnitudes.forEachIndexed { index, magnitude ->
            if (magnitude <= 0f) return@forEachIndexed
            val heightPx = (magnitude * size.height).coerceAtLeast(minHeightPx).coerceAtMost(size.height)
            drawRoundRect(
                color = barColor,
                topLeft = Offset(index * (barWidthPx + gapPx), size.height - heightPx),
                size = Size(barWidthPx, heightPx),
                cornerRadius = radius
            )
        }
    }
}
