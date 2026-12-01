package com.startune.music.presentation.components

import android.graphics.Matrix
import android.graphics.RectF
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LargeExtendedFloatingActionButton
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.asComposePath
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.graphics.shapes.CornerRounding
import androidx.graphics.shapes.RoundedPolygon
import androidx.graphics.shapes.toPath
import coil.request.ImageRequest
import com.startune.music.R
import com.startune.music.data.model.Song
import com.startune.music.data.preferences.CollagePattern
import com.startune.music.utils.shapes.RoundedStarShape
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.Dispatchers
import racra.compose.smooth_corner_rect_library.AbsoluteSmoothCornerShape

private val HomeSectionHorizontalPadding = 20.dp

/**
 * Full "For You Mix" hero section on the Home screen.
 * Each [CollagePattern] can define its own complete layout — header typography,
 * shuffle button placement, decorative vector geometry, and album-art arrangement —
 * while preserving consistent 20.dp horizontal alignment with the rest of HomeScreen.
 */
@Composable
fun YourMixHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    pattern: CollagePattern,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    when (pattern) {
        CollagePattern.COSMIC_SWIRL -> CosmicSwirlHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.HONEYCOMB_GROOVE -> HoneycombGrooveHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.VINYL_STACK -> VinylStackHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.PIXEL_MOSAIC -> PixelMosaicHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.STARDUST_SCATTER -> StardustScatterHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.SOFT_ORBIT -> SoftOrbitHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.ARROW_FANFARE -> ArrowFanfareHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.SUNNY_BLOOM -> SunnyBloomHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.PIXEL_COOKIE -> PixelCookieHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )

        CollagePattern.HEART_GARDEN -> HeartGardenHeroSection(
            songs = songs,
            subtitle = subtitle,
            isShuffleEnabled = isShuffleEnabled,
            isWideLayout = isWideLayout,
            onOpenDetails = onOpenDetails,
            onPlayShuffled = onPlayShuffled,
            onSongClick = onSongClick,
            onSongLongClick = onSongLongClick,
            modifier = modifier,
        )
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CosmicSwirlHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberCosmicSwirlTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }

    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .weight(0.42f)
                    .clickable(onClick = onOpenDetails),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            CosmicSwirlOrbitStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.58f)
                    .height(340.dp),
            )
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HomeSectionHorizontalPadding)
                    .clickable(onClick = onOpenDetails),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            CosmicSwirlOrbitStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(424.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CosmicSwirlOrbitStage(
    songs: ImmutableList<Song>,
    isShuffleEnabled: Boolean,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    val coreShape = remember { MaterialShapes.Cookie12Sided.asShape() }
    val pillShape = remember { RoundedCornerShape(percent = 50) }
    val rotatedSquareShape = remember { RoundedCornerShape(20.dp) }
    val cloverShape = remember { MaterialShapes.Clover4Leaf.asShape() }

    val ringColor = colors.onSurface
    val sparkleColor = colors.tertiaryContainer.copy(alpha = 0.75f)
    val surfaceSeparatorColor = colors.background

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val stageSize = minOf(maxWidth, maxHeight)
        val orbitCenterOffsetY = -stageSize * 0.025f

        // Concentric orbital rings and 4-point sparkle accents spanning edge-to-edge.
        Canvas(modifier = Modifier.fillMaxSize()) {
            val minDim = minOf(size.width, size.height)
            val center = Offset(size.width / 2f, size.height / 2f - minDim * 0.025f)
            val strokePx = 1.2.dp.toPx()

            drawCircle(
                color = ringColor.copy(alpha = 0.10f),
                radius = minDim * 0.27f,
                center = center,
                style = Stroke(width = strokePx),
            )
            drawCircle(
                color = ringColor.copy(alpha = 0.13f),
                radius = minDim * 0.37f,
                center = center,
                style = Stroke(width = strokePx),
            )
            drawCircle(
                color = ringColor.copy(alpha = 0.09f),
                radius = minDim * 0.465f,
                center = center,
                style = Stroke(width = strokePx),
            )

            drawFourPointSparkle(
                center = Offset(center.x + minDim * 0.125f, center.y - minDim * 0.32f),
                radius = minDim * 0.044f,
                color = sparkleColor,
            )
            drawFourPointSparkle(
                center = Offset(center.x - minDim * 0.445f, center.y - minDim * 0.045f),
                radius = minDim * 0.035f,
                color = sparkleColor.copy(alpha = 0.65f),
            )
            drawFourPointSparkle(
                center = Offset(center.x - minDim * 0.265f, center.y + minDim * 0.295f),
                radius = minDim * 0.040f,
                color = sparkleColor,
            )
        }

        // Orbiting satellites (slots 1..5) — strictly album art clipped to Material 3 Expressive shapes.
        songsToShow.getOrNull(1)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[1],
                width = stageSize * 0.225f,
                height = stageSize * 0.37f,
                offsetX = -stageSize * 0.265f,
                offsetY = orbitCenterOffsetY - stageSize * 0.255f,
                rotation = 42f,
                shape = pillShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(2)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[2],
                width = stageSize * 0.175f,
                height = stageSize * 0.175f,
                offsetX = stageSize * 0.305f,
                offsetY = orbitCenterOffsetY - stageSize * 0.275f,
                rotation = 0f,
                shape = CircleShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Middle-left tilted rounded square so both the tile and its album artwork rotate together.
        songsToShow.getOrNull(3)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[3],
                width = stageSize * 0.215f,
                height = stageSize * 0.215f,
                offsetX = -stageSize * 0.355f,
                offsetY = orbitCenterOffsetY + stageSize * 0.155f,
                rotation = -38f,
                shape = rotatedSquareShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(4)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[4],
                width = stageSize * 0.215f,
                height = stageSize * 0.215f,
                offsetX = stageSize * 0.385f,
                offsetY = orbitCenterOffsetY + stageSize * 0.05f,
                rotation = 0f,
                shape = CircleShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(5)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[5],
                width = stageSize * 0.245f,
                height = stageSize * 0.245f,
                offsetX = stageSize * 0.255f,
                offsetY = orbitCenterOffsetY + stageSize * 0.31f,
                rotation = -12f,
                shape = cloverShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Gravitational core (slot 0) in the center.
        songsToShow.getOrNull(0)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[0],
                width = stageSize * 0.45f,
                height = stageSize * 0.45f,
                offsetX = 0.dp,
                offsetY = orbitCenterOffsetY,
                rotation = 0f,
                shape = coreShape,
                borderColor = surfaceSeparatorColor,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Icon-only Shuffle button riding the bottom-left arc of the outer orbit ring.
        FilledIconButton(
            onClick = onPlayShuffled,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(x = -stageSize * 0.085f, y = orbitCenterOffsetY + stageSize * 0.43f)
                .size(74.dp)
                .border(3.dp, surfaceSeparatorColor, CircleShape),
            shape = CircleShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
            ),
        ) {
            Icon(
                painter = painterResource(R.drawable.rounded_shuffle_24),
                contentDescription = stringResource(R.string.cd_shuffle_play),
                modifier = Modifier.size(32.dp),
            )
        }
    }
}

@Composable
private fun CosmicOrbitalArtTile(
    request: ImageRequest?,
    width: Dp,
    height: Dp,
    offsetX: Dp,
    offsetY: Dp,
    rotation: Float,
    shape: Shape,
    borderColor: Color?,
    moreOptionsLabel: String,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)?,
) {
    val baseModifier = Modifier
        .offset(x = offsetX, y = offsetY)
        .size(width = width, height = height)
        .graphicsLayer { rotationZ = rotation }
        .combinedClickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null,
            onLongClickLabel = moreOptionsLabel,
            onLongClick = onLongClick,
            onClick = onClick,
        )
        .background(
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            shape = shape,
        )
        .clip(shape)

    SmartImage(
        model = request,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = if (borderColor != null) {
            baseModifier.border(2.5.dp, borderColor, shape)
        } else {
            baseModifier
        },
    )
}

private fun DrawScope.drawFourPointSparkle(
    center: Offset,
    radius: Float,
    color: Color,
) {
    val inner = radius * 0.22f
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        quadraticTo(center.x + inner * 0.4f, center.y - inner * 0.4f, center.x + radius, center.y)
        quadraticTo(center.x + inner * 0.4f, center.y + inner * 0.4f, center.x, center.y + radius)
        quadraticTo(center.x - inner * 0.4f, center.y + inner * 0.4f, center.x - radius, center.y)
        quadraticTo(center.x - inner * 0.4f, center.y - inner * 0.4f, center.x, center.y - radius)
        close()
    }
    drawPath(path = path, color = color)
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun HoneycombGrooveHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberHoneycombTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }

    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .weight(0.42f)
                    .clickable(onClick = onOpenDetails),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            HoneycombGrooveStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.58f)
                    .height(340.dp),
            )
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HomeSectionHorizontalPadding)
                    .clickable(onClick = onOpenDetails),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom,
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(bottom = 5.dp),
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            HoneycombGrooveStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(540.dp),
            )
        }
    }
}

@Composable
private fun HoneycombGrooveStage(
    songs: ImmutableList<Song>,
    isShuffleEnabled: Boolean,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    // True flat-top rounded hexagon for exact, gap-uniform honeycomb tessellation.
    val hexPolygon = remember {
        RoundedPolygon(
            numVertices = 6,
            rounding = CornerRounding(radius = 0.22f),
        )
    }
    val hexShape = remember(hexPolygon) { hexPolygon.asShape() }
    val ghostStrokeColor = colors.onSurface.copy(alpha = 0.11f)

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val gap = 8.dp
        val verticalSafeMargin = 6.dp
        val sqrt3Over2 = 0.8660254f
        // Fit 3 interlocking flat-top columns edge-to-edge: width = 2.5 * S + 1.732 * gap
        val cellByWidth = (maxWidth - gap * 2.2f) / 2.5f
        // Full vertical span including ghost combs at row = ±1.5f: 3 * dyCol + cellSize
        val cellByHeight = (maxHeight - verticalSafeMargin * 2f - gap * 3f) / (3f * sqrt3Over2 + 1f)
        val cellSize = minOf(cellByWidth, cellByHeight)

        val dyCol = cellSize * sqrt3Over2 + gap
        val dxCol = cellSize * 0.75f + gap * sqrt3Over2

        // Faint outline-only empty comb cells extending the lattice cleanly inside the stage bounds.
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cellPx = cellSize.toPx()
            val dxPx = dxCol.toPx()
            val dyPx = dyCol.toPx()
            val outline = hexShape.createOutline(
                size = Size(cellPx, cellPx),
                layoutDirection = layoutDirection,
                density = this,
            ) as Outline.Generic

            val ghostSlots = listOf(
                -1f to -1.5f,
                1f to -1.5f,
                -1f to 1.5f,
                1f to 1.5f,
            )
            val stroke = Stroke(width = 1.25.dp.toPx())
            ghostSlots.forEach { (col, row) ->
                val left = size.width / 2f + col * dxPx - cellPx / 2f
                val top = size.height / 2f + row * dyPx - cellPx / 2f
                translate(left = left, top = top) {
                    drawPath(path = outline.path, color = ghostStrokeColor, style = stroke)
                }
            }
        }

        // 6 interlocking album-art hexagon cells (col, rowOffset):
        // Center hero (0, 0), Top (0, -1), Bottom (0, +1),
        // Upper-Left (-1, -0.5), Lower-Left (-1, +0.5), Lower-Right (+1, +0.5).
        val artSlots = listOf(
            0f to 0f,
            0f to -1f,
            -1f to -0.5f,
            -1f to 0.5f,
            0f to 1f,
            1f to 0.5f,
        )

        artSlots.forEachIndexed { idx, (col, row) ->
            songsToShow.getOrNull(idx)?.let { song ->
                CosmicOrbitalArtTile(
                    request = requests[idx],
                    width = cellSize,
                    height = cellSize,
                    offsetX = dxCol * col,
                    offsetY = dyCol * row,
                    rotation = 0f,
                    shape = hexShape,
                    borderColor = null,
                    moreOptionsLabel = moreOptionsLabel,
                    onClick = { onSongClick(song) },
                    onLongClick = onSongLongClick?.let { { it(song) } },
                )
            }
        }

        // Icon-only hexagonal Shuffle cell interlocked into the upper-right pocket (+1, -0.5).
        FilledIconButton(
            onClick = onPlayShuffled,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(x = dxCol, y = dyCol * -0.5f)
                .size(cellSize),
            shape = hexShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
            ),
        ) {
            Icon(
                painter = painterResource(R.drawable.rounded_shuffle_24),
                contentDescription = stringResource(R.string.cd_shuffle_play),
                modifier = Modifier.size(36.dp),
            )
        }
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun VinylStackHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberVinylStackTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }

    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .weight(0.42f)
                    .clickable(onClick = onOpenDetails),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            VinylStackStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.58f)
                    .height(330.dp),
            )
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HomeSectionHorizontalPadding)
                    .clickable(onClick = onOpenDetails),
                verticalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            VinylStackStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(396.dp),
            )
        }
    }
}

@Composable
private fun VinylStackStage(
    songs: ImmutableList<Song>,
    isShuffleEnabled: Boolean,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    val heroSleeveShape = remember { RoundedCornerShape(24.dp) }
    val miniSleeveShape = remember { RoundedCornerShape(18.dp) }
    val cutoutBorderColor = colors.background
    val grooveAccentColor = colors.onSurface
    val platterLineColor = colors.onSurface.copy(alpha = 0.09f)

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val w = maxWidth
        val h = maxHeight
        val unit = minOf(w, h)

        val heroSleeveSize = unit * 0.49f
        val heroDiscSize = unit * 0.45f
        val heroY = -h * 0.21f
        val stackY = h * 0.25f

        // Subtle turntable platter arc behind the upper hero LP + shelf divider under the lower stack.
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = 1.25.dp.toPx()
            val discCenter = Offset(
                x = size.width / 2f + (w * 0.14f).toPx(),
                y = size.height / 2f + heroY.toPx(),
            )
            drawCircle(
                color = platterLineColor,
                radius = (heroDiscSize * 0.57f).toPx(),
                center = discCenter,
                style = Stroke(width = strokePx),
            )
            drawCircle(
                color = platterLineColor.copy(alpha = 0.06f),
                radius = (heroDiscSize * 0.67f).toPx(),
                center = discCenter,
                style = Stroke(width = strokePx),
            )

        }

        // Slot 1: Hero Vinyl LP disc sliding out to the right from behind the record sleeve.
        songsToShow.getOrNull(1)?.let { song ->
            VinylDiscArtTile(
                request = requests[1],
                size = heroDiscSize,
                offsetX = w * 0.14f,
                offsetY = heroY,
                cutoutBorderColor = cutoutBorderColor,
                grooveColor = grooveAccentColor,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Slot 0: Hero square Record Sleeve in the foreground on the upper-left.
        songsToShow.getOrNull(0)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[0],
                width = heroSleeveSize,
                height = heroSleeveSize,
                offsetX = -w * 0.18f,
                offsetY = heroY,
                rotation = -2f,
                shape = heroSleeveShape,
                borderColor = cutoutBorderColor,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Lower cascading vinyl crate stack (slots 2..5) spanning edge-to-edge.
        songsToShow.getOrNull(2)?.let { song ->
            VinylDiscArtTile(
                request = requests[2],
                size = unit * 0.28f,
                offsetX = -w * 0.34f,
                offsetY = stackY,
                cutoutBorderColor = cutoutBorderColor,
                grooveColor = grooveAccentColor,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(3)?.let { song ->
            VinylDiscArtTile(
                request = requests[3],
                size = unit * 0.31f,
                offsetX = -w * 0.11f,
                offsetY = stackY + 6.dp,
                cutoutBorderColor = cutoutBorderColor,
                grooveColor = grooveAccentColor,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(4)?.let { song ->
            VinylDiscArtTile(
                request = requests[4],
                size = unit * 0.31f,
                offsetX = w * 0.13f,
                offsetY = stackY - 2.dp,
                cutoutBorderColor = cutoutBorderColor,
                grooveColor = grooveAccentColor,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(5)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[5],
                width = unit * 0.27f,
                height = unit * 0.27f,
                offsetX = w * 0.34f,
                offsetY = stackY + 4.dp,
                rotation = 7f,
                shape = miniSleeveShape,
                borderColor = cutoutBorderColor,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Icon-only turntable Shuffle button positioned cleanly at the upper-right edge.
        FilledIconButton(
            onClick = onPlayShuffled,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(x = w * 0.36f, y = heroY - heroDiscSize * 0.34f)
                .size(72.dp)
                .border(3.dp, cutoutBorderColor, CircleShape),
            shape = CircleShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
            ),
        ) {
            Icon(
                painter = painterResource(R.drawable.rounded_shuffle_24),
                contentDescription = stringResource(R.string.cd_shuffle_play),
                modifier = Modifier.size(30.dp),
            )
        }
    }
}

@Composable
private fun VinylDiscArtTile(
    request: ImageRequest?,
    size: Dp,
    offsetX: Dp,
    offsetY: Dp,
    cutoutBorderColor: Color,
    grooveColor: Color,
    moreOptionsLabel: String,
    onClick: () -> Unit,
    onLongClick: (() -> Unit)?,
) {
    Box(
        modifier = Modifier
            .offset(x = offsetX, y = offsetY)
            .size(size)
            .combinedClickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onLongClickLabel = moreOptionsLabel,
                onLongClick = onLongClick,
                onClick = onClick,
            )
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = CircleShape,
            )
            .clip(CircleShape)
            .border(3.dp, cutoutBorderColor, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        SmartImage(
            model = request,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        // Subtle vinyl grooves and center spindle hole drawn in pure vector geometry.
        Canvas(modifier = Modifier.fillMaxSize()) {
            val r = this.size.minDimension / 2f
            val center = Offset(this.size.width / 2f, this.size.height / 2f)
            val grooveStroke = Stroke(width = 1.dp.toPx())
            drawCircle(
                color = grooveColor.copy(alpha = 0.16f),
                radius = r * 0.84f,
                center = center,
                style = grooveStroke,
            )
            drawCircle(
                color = grooveColor.copy(alpha = 0.12f),
                radius = r * 0.68f,
                center = center,
                style = grooveStroke,
            )
            // Center label ring + spindle cutout.
            drawCircle(
                color = grooveColor.copy(alpha = 0.24f),
                radius = r * 0.25f,
                center = center,
                style = Stroke(width = 1.4.dp.toPx()),
            )
            drawCircle(
                color = cutoutBorderColor,
                radius = r * 0.11f,
                center = center,
            )
        }
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PixelMosaicHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val titleStyle = rememberPixelMosaicTitleStyle()

    PixelMosaicStage(
        songs = songs,
        title = rawTitle,
        subtitle = subtitle,
        titleStyle = titleStyle,
        isShuffleEnabled = isShuffleEnabled,
        onOpenDetails = onOpenDetails,
        onPlayShuffled = onPlayShuffled,
        onSongClick = onSongClick,
        onSongLongClick = onSongLongClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = HomeSectionHorizontalPadding)
            .height(if (isWideLayout) 340.dp else 432.dp),
    )
}

/**
 * True 8-bit stepped-corner pixel block shape: cuts a crisp two-step right-angle stair
 * at all four corners so tiles read unmistakably as pixel art blocks.
 */
private class PixelSteppedSquareShape(private val stepDp: Dp = 6.dp) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val s = with(density) { stepDp.toPx() }.coerceAtMost(minOf(size.width, size.height) * 0.2f)
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(s * 2f, 0f)
            lineTo(w - s * 2f, 0f)
            lineTo(w - s * 2f, s)
            lineTo(w - s, s)
            lineTo(w - s, s * 2f)
            lineTo(w, s * 2f)
            lineTo(w, h - s * 2f)
            lineTo(w - s, h - s * 2f)
            lineTo(w - s, h - s)
            lineTo(w - s * 2f, h - s)
            lineTo(w - s * 2f, h)
            lineTo(s * 2f, h)
            lineTo(s * 2f, h - s)
            lineTo(s, h - s)
            lineTo(s, h - s * 2f)
            lineTo(0f, h - s * 2f)
            lineTo(0f, s * 2f)
            lineTo(s, s * 2f)
            lineTo(s, s)
            lineTo(s * 2f, s)
            close()
        }
        return Outline.Generic(path)
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PixelMosaicStage(
    songs: ImmutableList<Song>,
    title: String,
    subtitle: String,
    titleStyle: TextStyle,
    isShuffleEnabled: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    val steppedShape = remember { PixelSteppedSquareShape(stepDp = 6.dp) }
    val steppedCompactShape = remember { PixelSteppedSquareShape(stepDp = 5.dp) }
    val pixelCircleShape = remember { MaterialShapes.PixelCircle.asShape() }
    val pixelTriangleShape = remember { MaterialShapes.PixelTriangle.asShape() }

    val gap = 8.dp
    val pixelDotColor = colors.onSurface.copy(alpha = 0.08f)
    val accentPixelColor = colors.tertiaryContainer.copy(alpha = 0.55f)
    val accentPixelSecondary = colors.primaryContainer.copy(alpha = 0.45f)

    // Out-of-the-box 3-band pixel mosaic where the title & subtitle live INSIDE the middle mosaic row:
    // Row 1: [Stepped Pixel Cover 0] | [PixelCircle Cover 1] | [Stepped Pixel Shuffle Block]
    // Row 2: [Stepped Pixel Title Block ("For You Mix" + subtitle)] | [Stepped Pixel Cover 2]
    // Row 3: [PixelTriangle Cover 3] | [Stepped Pixel Cover 4] | [PixelCircle Cover 5]
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(gap),
    ) {
        // Row 1: Artwork leads at the top + Shuffle pixel block at top-right
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.96f),
            horizontalArrangement = Arrangement.spacedBy(gap),
        ) {
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(0),
                request = requests.getOrNull(0),
                shape = steppedShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1.28f)
                    .fillMaxHeight(),
            )

            PixelMosaicArtTile(
                song = songsToShow.getOrNull(1),
                request = requests.getOrNull(1),
                shape = pixelCircleShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.95f)
                    .fillMaxHeight(),
            )

            FilledIconButton(
                onClick = onPlayShuffled,
                modifier = Modifier
                    .weight(0.92f)
                    .fillMaxHeight(),
                shape = steppedCompactShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                    contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
                ),
            ) {
                Icon(
                    painter = painterResource(R.drawable.rounded_shuffle_24),
                    contentDescription = stringResource(R.string.cd_shuffle_play),
                    modifier = Modifier.size(34.dp),
                )
            }
        }

        // Row 2: Integrated Pixel Header Card on the left + Stepped Pixel Cover 2 on the right
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.12f),
            horizontalArrangement = Arrangement.spacedBy(gap),
        ) {
            Box(
                modifier = Modifier
                    .weight(1.88f)
                    .fillMaxHeight()
                    .clip(steppedShape)
                    .background(colors.surfaceContainerHigh)
                    .clickable(onClick = onOpenDetails),
            ) {
                // Subtle 8-bit pixel dot matrix + corner pixel bits drawn purely in Canvas
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val px = 6.dp.toPx()
                    val spacing = 16.dp.toPx()
                    var y = spacing
                    while (y < size.height - spacing * 0.5f) {
                        var x = spacing
                        while (x < size.width - spacing * 0.5f) {
                            drawRect(
                                color = pixelDotColor,
                                topLeft = Offset(x, y),
                                size = Size(2.dp.toPx(), 2.dp.toPx()),
                            )
                            x += spacing
                        }
                        y += spacing
                    }
                    // Tiny decorative 8-bit mosaic cluster at top-right corner of the title block
                    val rx = size.width - px * 4f
                    val ry = px * 2f
                    drawRect(color = accentPixelColor, topLeft = Offset(rx, ry), size = Size(px, px))
                    drawRect(color = accentPixelSecondary, topLeft = Offset(rx + px * 1.4f, ry), size = Size(px, px))
                    drawRect(color = accentPixelColor.copy(alpha = 0.35f), topLeft = Offset(rx + px * 1.4f, ry + px * 1.4f), size = Size(px, px))
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = title,
                        style = titleStyle,
                        color = colors.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }

            PixelMosaicArtTile(
                song = songsToShow.getOrNull(2),
                request = requests.getOrNull(2),
                shape = steppedShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1.12f)
                    .fillMaxHeight(),
            )
        }

        // Row 3: PixelTriangle + Stepped Pixel Brick + PixelCircle
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.96f),
            horizontalArrangement = Arrangement.spacedBy(gap),
        ) {
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(3),
                request = requests.getOrNull(3),
                shape = pixelTriangleShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.98f)
                    .fillMaxHeight(),
            )

            PixelMosaicArtTile(
                song = songsToShow.getOrNull(4),
                request = requests.getOrNull(4),
                shape = steppedShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1.18f)
                    .fillMaxHeight(),
            )

            PixelMosaicArtTile(
                song = songsToShow.getOrNull(5),
                request = requests.getOrNull(5),
                shape = pixelCircleShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.98f)
                    .fillMaxHeight(),
            )
        }
    }
}

@Composable
private fun PixelMosaicArtTile(
    song: Song?,
    request: ImageRequest?,
    shape: Shape,
    moreOptionsLabel: String,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    if (song == null) {
        Box(
            modifier = modifier
                .clip(shape)
                .background(MaterialTheme.colorScheme.surfaceContainerLow),
        )
        return
    }

    SmartImage(
        model = request,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .combinedClickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onLongClickLabel = moreOptionsLabel,
                onLongClick = onSongLongClick?.let { { it(song) } },
                onClick = { onSongClick(song) },
            )
            .background(
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                shape = shape,
            )
            .clip(shape),
    )
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberPixelMosaicTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(760),
                        FontVariation.width(105f),
                        FontVariation.Setting("ROND", 0f),
                        FontVariation.Setting("XTRA", 460f),
                        FontVariation.Setting("YOPQ", 90f),
                        FontVariation.Setting("YTLC", 500f),
                    ),
                ),
            ),
            fontWeight = FontWeight(800),
            fontSize = 34.sp,
            lineHeight = 34.sp,
            letterSpacing = (-0.5).sp,
        )
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun StardustScatterHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberStardustScatterTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }

    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .weight(0.42f)
                    .clickable(onClick = onOpenDetails),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            StardustScatterStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.58f)
                    .height(340.dp),
            )
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            // Right-aligned airy constellation header balancing the upper-left hero star.
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HomeSectionHorizontalPadding)
                    .clickable(onClick = onOpenDetails),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            StardustScatterStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(430.dp),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun StardustScatterStage(
    songs: ImmutableList<Song>,
    isShuffleEnabled: Boolean,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    val heroStarShape = remember { MaterialShapes.SoftBurst.asShape() }
    val fourPointStarShape = remember { RoundedStarShape(sides = 4, curve = 0.16, rotation = 45f) }
    val sunnyStarShape = remember { MaterialShapes.Sunny.asShape() }
    val fivePointStarShape = remember { RoundedStarShape(sides = 5, curve = 0.14, rotation = -14f) }
    val flowerStarShape = remember { MaterialShapes.Flower.asShape() }
    val boomStarShape = remember { MaterialShapes.Boom.asShape() }
    val shuffleStarShape = remember { MaterialShapes.Cookie6Sided.asShape() }

    val constellationLineColor = colors.onSurface.copy(alpha = 0.10f)
    val stardustDotColor = colors.onSurface.copy(alpha = 0.22f)
    val sparkleColor = colors.tertiaryContainer.copy(alpha = 0.80f)

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val w = maxWidth
        val h = maxHeight
        val unit = minOf(w, h)

        // Normalized constellation node positions (xFraction of w, yFraction of h) — all safely inside bounds.
        val node0 = -0.23f to -0.23f // Hero upper-left star
        val node1 = 0.30f to -0.26f  // Upper-right 4-point star
        val node2 = 0.17f to 0.03f   // Center-right radiant star
        val node3 = -0.33f to 0.12f  // Mid-left 5-point star
        val node4 = 0.02f to 0.34f   // Bottom-center flower star
        val node5 = 0.34f to 0.28f   // Bottom-right boom star
        val shuffleNode = -0.25f to 0.36f // Lower-left constellation Shuffle star

        // Constellation lines + scattered stardust pinpoints & mini 4-point sparkles.
        Canvas(modifier = Modifier.fillMaxSize()) {
            fun pos(node: Pair<Float, Float>): Offset = Offset(
                x = size.width / 2f + size.width * node.first,
                y = size.height / 2f + size.height * node.second,
            )

            val edges = listOf(
                node0 to node1,
                node0 to node2,
                node0 to node3,
                node1 to node2,
                node2 to node5,
                node2 to node4,
                node3 to shuffleNode,
                shuffleNode to node4,
                node4 to node5,
            )
            val lineStroke = 1.15.dp.toPx()
            edges.forEach { (a, b) ->
                drawLine(
                    color = constellationLineColor,
                    start = pos(a),
                    end = pos(b),
                    strokeWidth = lineStroke,
                )
            }

            // Scattered stardust sparkles & tiny starlight dots in open sky pockets.
            val sparkles = listOf(
                Triple(0.05f, -0.34f, 0.036f),
                Triple(-0.02f, -0.06f, 0.028f),
                Triple(0.41f, -0.05f, 0.032f),
                Triple(-0.11f, 0.17f, 0.030f),
                Triple(0.22f, 0.42f, 0.026f),
            )
            val minDim = minOf(size.width, size.height)
            sparkles.forEach { (fx, fy, fr) ->
                drawFourPointSparkle(
                    center = Offset(size.width / 2f + size.width * fx, size.height / 2f + size.height * fy),
                    radius = minDim * fr,
                    color = sparkleColor,
                )
            }

            val dustDots = listOf(
                Triple(-0.42f, -0.35f, 2.5f),
                Triple(0.14f, -0.18f, 2.0f),
                Triple(-0.08f, -0.39f, 2.0f),
                Triple(0.44f, -0.37f, 2.2f),
                Triple(-0.44f, -0.05f, 2.2f),
                Triple(0.30f, 0.14f, 1.8f),
                Triple(-0.42f, 0.34f, 2.4f),
                Triple(-0.08f, 0.44f, 2.0f),
                Triple(0.43f, 0.43f, 2.2f),
            )
            dustDots.forEach { (fx, fy, radiusDp) ->
                drawCircle(
                    color = stardustDotColor,
                    radius = radiusDp.dp.toPx(),
                    center = Offset(size.width / 2f + size.width * fx, size.height / 2f + size.height * fy),
                )
            }
        }

        // 6 distinct star-clipped album art tiles
        songsToShow.getOrNull(0)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[0],
                width = unit * 0.44f,
                height = unit * 0.44f,
                offsetX = w * node0.first,
                offsetY = h * node0.second,
                rotation = -6f,
                shape = heroStarShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(1)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[1],
                width = unit * 0.28f,
                height = unit * 0.28f,
                offsetX = w * node1.first,
                offsetY = h * node1.second,
                rotation = 0f,
                shape = fourPointStarShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(2)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[2],
                width = unit * 0.31f,
                height = unit * 0.31f,
                offsetX = w * node2.first,
                offsetY = h * node2.second,
                rotation = 8f,
                shape = sunnyStarShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(3)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[3],
                width = unit * 0.30f,
                height = unit * 0.30f,
                offsetX = w * node3.first,
                offsetY = h * node3.second,
                rotation = 0f,
                shape = fivePointStarShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(4)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[4],
                width = unit * 0.25f,
                height = unit * 0.25f,
                offsetX = w * node4.first,
                offsetY = h * node4.second,
                rotation = 12f,
                shape = flowerStarShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(5)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[5],
                width = unit * 0.28f,
                height = unit * 0.28f,
                offsetX = w * node5.first,
                offsetY = h * node5.second,
                rotation = -10f,
                shape = boomStarShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Star-cookie Shuffle button acting as a constellation node on the lower-left.
        FilledIconButton(
            onClick = onPlayShuffled,
            modifier = Modifier
                .align(Alignment.Center)
                .offset(x = w * shuffleNode.first, y = h * shuffleNode.second)
                .size(76.dp),
            shape = shuffleStarShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
            ),
        ) {
            Icon(
                painter = painterResource(R.drawable.rounded_shuffle_24),
                contentDescription = stringResource(R.string.cd_shuffle_play),
                modifier = Modifier.size(30.dp),
            )
        }
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberStardustScatterTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(540),
                        FontVariation.width(136f),
                        FontVariation.Setting("ROND", 85f),
                        FontVariation.Setting("XTRA", 530f),
                        FontVariation.Setting("YOPQ", 85f),
                        FontVariation.Setting("YTLC", 515f),
                    ),
                ),
            ),
            fontWeight = FontWeight(600),
            fontSize = 36.sp,
            lineHeight = 40.sp,
            letterSpacing = 0.8.sp,
        )
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SoftOrbitHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberSoftOrbitTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }

    SoftOrbitStage(
        songs = songs,
        title = singleLineTitle,
        subtitle = subtitle,
        titleStyle = titleStyle,
        isShuffleEnabled = isShuffleEnabled,
        onOpenDetails = onOpenDetails,
        onPlayShuffled = onPlayShuffled,
        onSongClick = onSongClick,
        onSongLongClick = onSongLongClick,
        modifier = modifier
            .fillMaxWidth()
            .height(if (isWideLayout) 360.dp else 448.dp),
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SoftOrbitStage(
    songs: ImmutableList<Song>,
    title: String,
    subtitle: String,
    titleStyle: TextStyle,
    isShuffleEnabled: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    // Cohesive, calm family of soft orbital shapes: smooth capsules + soft circles/squircle clouds.
    val softSquircleShape = remember { RoundedCornerShape(34.dp) }
    val pillShape = remember { RoundedCornerShape(percent = 50) }

    val ellipseColor = colors.onSurface.copy(alpha = 0.09f)
    val ellipseAccentColor = colors.tertiaryContainer.copy(alpha = 0.22f)

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val w = maxWidth
        val h = maxHeight

        // Wide, edge-to-edge elliptical orbit tracks sweeping calmly behind the tiles.
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokePx = 1.25.dp.toPx()
            val center = Offset(size.width / 2f, size.height / 2f)

            rotate(degrees = -10f, pivot = center) {
                val ovalW = size.width * 0.98f
                val ovalH = size.height * 0.72f
                drawOval(
                    color = ellipseColor,
                    topLeft = Offset(center.x - ovalW / 2f, center.y - ovalH / 2f),
                    size = Size(ovalW, ovalH),
                    style = Stroke(width = strokePx),
                )
            }
            rotate(degrees = 8f, pivot = center) {
                val ovalW = size.width * 0.92f
                val ovalH = size.height * 0.62f
                drawOval(
                    color = ellipseAccentColor,
                    topLeft = Offset(center.x - ovalW / 2f, center.y - ovalH / 2f),
                    size = Size(ovalW, ovalH),
                    style = Stroke(width = strokePx),
                )
            }
        }

        // Upper soft orbital arc (edge-to-edge wide capsules + soft circle)
        songsToShow.getOrNull(0)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[0],
                width = w * 0.34f,
                height = h * 0.26f,
                offsetX = -w * 0.30f,
                offsetY = -h * 0.30f,
                rotation = -14f,
                shape = pillShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(1)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[1],
                width = w * 0.26f,
                height = w * 0.26f,
                offsetX = w * 0.04f,
                offsetY = -h * 0.34f,
                rotation = 0f,
                shape = CircleShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(2)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[2],
                width = w * 0.29f,
                height = h * 0.27f,
                offsetX = w * 0.33f,
                offsetY = -h * 0.26f,
                rotation = 10f,
                shape = softSquircleShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Center calm eye: Title + Subtitle on the left, Pill Shuffle capsule on the right.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable(onClick = onOpenDetails),
                verticalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                Text(
                    text = title,
                    style = titleStyle,
                    color = colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            FilledIconButton(
                onClick = onPlayShuffled,
                modifier = Modifier.size(width = 76.dp, height = 56.dp),
                shape = pillShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                    contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
                ),
            ) {
                Icon(
                    painter = painterResource(R.drawable.rounded_shuffle_24),
                    contentDescription = stringResource(R.string.cd_shuffle_play),
                    modifier = Modifier.size(28.dp),
                )
            }
        }

        // Lower soft orbital arc (edge-to-edge wide capsules + soft circle)
        songsToShow.getOrNull(3)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[3],
                width = w * 0.29f,
                height = h * 0.27f,
                offsetX = -w * 0.33f,
                offsetY = h * 0.27f,
                rotation = -10f,
                shape = softSquircleShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(4)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[4],
                width = w * 0.25f,
                height = w * 0.25f,
                offsetX = -w * 0.02f,
                offsetY = h * 0.34f,
                rotation = 0f,
                shape = CircleShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        songsToShow.getOrNull(5)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[5],
                width = w * 0.35f,
                height = h * 0.26f,
                offsetX = w * 0.29f,
                offsetY = h * 0.28f,
                rotation = -14f,
                shape = pillShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberSoftOrbitTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(580),
                        FontVariation.width(116f),
                        FontVariation.Setting("ROND", 100f),
                        FontVariation.Setting("XTRA", 515f),
                        FontVariation.Setting("YOPQ", 85f),
                        FontVariation.Setting("YTLC", 515f),
                    ),
                ),
            ),
            fontWeight = FontWeight(640),
            fontSize = 35.sp,
            lineHeight = 38.sp,
            letterSpacing = 0.2.sp,
        )
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ArrowFanfareHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberArrowFanfareTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }
    val colors = MaterialTheme.colorScheme
    val arrowButtonShape = remember { MaterialShapes.Arrow.asShape(rotationDegrees = 90f) }

    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(
                modifier = Modifier.weight(0.42f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Column(
                    modifier = Modifier.clickable(onClick = onOpenDetails),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = singleLineTitle,
                        style = titleStyle,
                        color = colors.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                FilledIconButton(
                    onClick = onPlayShuffled,
                    modifier = Modifier.size(68.dp),
                    shape = arrowButtonShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                        contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
                    ),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.rounded_shuffle_24),
                        contentDescription = stringResource(R.string.cd_shuffle_play),
                        modifier = Modifier.size(28.dp),
                    )
                }
            }

            ArrowFanfareStage(
                songs = songs,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.58f)
                    .height(336.dp),
            )
        }
    } else {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
        ) {
            // Kinetic header row: bold title/subtitle on left + right-pointing Arrow Shuffle button on right.
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onOpenDetails),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Text(
                        text = singleLineTitle,
                        style = titleStyle,
                        color = colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                FilledIconButton(
                    onClick = onPlayShuffled,
                    modifier = Modifier.size(70.dp),
                    shape = arrowButtonShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                        contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
                    ),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.rounded_shuffle_24),
                        contentDescription = stringResource(R.string.cd_shuffle_play),
                        modifier = Modifier.size(28.dp),
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            ArrowFanfareStage(
                songs = songs,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(386.dp),
            )
        }
    }
}

/**
 * Forward-leaning rounded parallelogram for kinetic left-to-right sweep banners.
 */
private class KineticSlantShape(
    private val slantDp: Dp = 22.dp,
    private val cornerDp: Dp = 18.dp,
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val slant = with(density) { slantDp.toPx() }.coerceAtMost(size.width * 0.24f)
        val r = with(density) { cornerDp.toPx() }.coerceAtMost(minOf(size.width, size.height) * 0.28f)
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(slant + r, 0f)
            lineTo(w - r, 0f)
            quadraticTo(w, 0f, w - slant * 0.25f, r)
            lineTo(w - slant, h - r)
            quadraticTo(w - slant - r * 0.2f, h, w - slant - r, h)
            lineTo(r, h)
            quadraticTo(0f, h, slant * 0.25f, h - r)
            lineTo(slant, r)
            quadraticTo(slant + r * 0.2f, 0f, slant + r, 0f)
            close()
        }
        return Outline.Generic(path)
    }
}

/**
 * Wide forward-pointing chevron ribbon that fills horizontal space cleanly.
 */
private class ForwardChevronRibbonShape(private val tipDp: Dp = 28.dp) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density,
    ): Outline {
        val tip = with(density) { tipDp.toPx() }.coerceAtMost(size.width * 0.28f)
        val w = size.width
        val h = size.height
        val cy = h / 2f
        val r = (h * 0.14f).coerceAtMost(14f)
        val path = Path().apply {
            moveTo(r, 0f)
            lineTo(w - tip, 0f)
            lineTo(w, cy)
            lineTo(w - tip, h)
            lineTo(r, h)
            quadraticTo(0f, h, 0f, h - r)
            lineTo(0f, r)
            quadraticTo(0f, 0f, r, 0f)
            close()
        }
        return Outline.Generic(path)
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ArrowFanfareStage(
    songs: ImmutableList<Song>,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    val slantShape = remember { KineticSlantShape(slantDp = 20.dp, cornerDp = 16.dp) }
    val arrowShape = remember { MaterialShapes.Arrow.asShape(rotationDegrees = 0f) }
    val stopSignShape = remember {
        RoundedPolygon(
            numVertices = 8,
            rounding = CornerRounding(radius = 0.14f),
        ).asShape(rotationDegrees = 22.5f)
    }
    val warningDiamondShape = remember {
        RoundedPolygon(
            numVertices = 4,
            rounding = CornerRounding(radius = 0.22f),
        ).asShape()
    }
    val triangleShape = remember { MaterialShapes.Triangle.asShape(rotationDegrees = 180f) }
    val chevronRibbonShape = remember { ForwardChevronRibbonShape(tipDp = 30.dp) }

    val gap = 10.dp
    val chevronTrailPrimary = colors.tertiaryContainer.copy(alpha = 0.72f)
    val chevronTrailMuted = colors.onSurface.copy(alpha = 0.18f)

    // 3-band directional fanfare sweeping cleanly left-to-right:
    // Row 1: [Forward Slant Banner (slot 0)] + [Arrowhead (slot 1)]
    // Row 2: [Fan (slot 2)] + [Gem (slot 3)] + [Forward Triangle (slot 4)]
    // Row 3: [Wide Forward Chevron Ribbon (slot 5)] + [Vector Chevron Fanfare Trail]
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(gap),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.08f),
            horizontalArrangement = Arrangement.spacedBy(gap),
        ) {
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(0),
                request = requests.getOrNull(0),
                shape = slantShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1.55f)
                    .fillMaxHeight(),
            )
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(1),
                request = requests.getOrNull(1),
                shape = arrowShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1.0f)
                    .fillMaxHeight(),
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.98f),
            horizontalArrangement = Arrangement.spacedBy(gap),
        ) {
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(2),
                request = requests.getOrNull(2),
                shape = stopSignShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(3),
                request = requests.getOrNull(3),
                shape = warningDiamondShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(4),
                request = requests.getOrNull(4),
                shape = triangleShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.86f),
            horizontalArrangement = Arrangement.spacedBy(gap),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PixelMosaicArtTile(
                song = songsToShow.getOrNull(5),
                request = requests.getOrNull(5),
                shape = chevronRibbonShape,
                moreOptionsLabel = moreOptionsLabel,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(1.85f)
                    .fillMaxHeight(),
            )

            // Echoing forward chevron fanfare trail (pure Canvas strokes, zero extra images).
            Canvas(
                modifier = Modifier
                    .weight(0.75f)
                    .fillMaxHeight(),
            ) {
                val stroke = Stroke(
                    width = 4.dp.toPx(),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                )
                val cy = size.height / 2f
                val halfH = size.height * 0.28f
                val step = size.width * 0.28f
                val chevronColors = listOf(
                    chevronTrailMuted,
                    chevronTrailPrimary.copy(alpha = 0.5f),
                    chevronTrailPrimary,
                )
                chevronColors.forEachIndexed { idx, color ->
                    val startX = size.width * 0.12f + idx * step
                    val tipX = startX + halfH * 0.72f
                    val path = Path().apply {
                        moveTo(startX, cy - halfH)
                        lineTo(tipX, cy)
                        lineTo(startX, cy + halfH)
                    }
                    drawPath(path = path, color = color, style = stroke)
                }
            }
        }
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberArrowFanfareTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(760),
                        FontVariation.width(108f),
                        FontVariation.Setting("ROND", 25f),
                        FontVariation.Setting("XTRA", 490f),
                        FontVariation.Setting("YOPQ", 92f),
                        FontVariation.Setting("YTLC", 500f),
                    ),
                ),
            ),
            fontWeight = FontWeight(780),
            fontSize = 35.sp,
            lineHeight = 38.sp,
            letterSpacing = (-0.4).sp,
        )
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SunnyBloomHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberSunnyBloomTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }

    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(
                modifier = Modifier
                    .weight(0.42f)
                    .clickable(onClick = onOpenDetails),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            SunnyBloomStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.58f)
                    .height(340.dp),
            )
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            // Radiant 6-petal flower blooms immediately at the top.
            SunnyBloomStage(
                songs = songs,
                isShuffleEnabled = isShuffleEnabled,
                onPlayShuffled = onPlayShuffled,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(406.dp),
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Centered botanical caption anchored cleanly below the bloom.
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HomeSectionHorizontalPadding)
                    .clickable(onClick = onOpenDetails),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = singleLineTitle,
                    style = titleStyle,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun SunnyBloomStage(
    songs: ImmutableList<Song>,
    isShuffleEnabled: Boolean,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    val sunHeartShape = remember { MaterialShapes.Sunny.asShape() }
    val flowerPetalShape = remember { MaterialShapes.Flower.asShape() }
    val cloverPetalShape = remember { MaterialShapes.Clover4Leaf.asShape() }

    val rayPrimaryColor = colors.tertiaryContainer.copy(alpha = 0.24f)
    val raySecondaryColor = colors.onSurface.copy(alpha = 0.09f)
    val haloRingColor = colors.onSurface.copy(alpha = 0.08f)

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val stageSize = minOf(maxWidth, maxHeight)
        val petalOrbitRadius = stageSize * 0.335f
        val petalSize = stageSize * 0.295f

        // 12 radiating sunbeams fanning outward from the central sun heart (bounded cleanly inside stage).
        Canvas(modifier = Modifier.fillMaxSize()) {
            val minDim = minOf(size.width, size.height)
            val center = Offset(size.width / 2f, size.height / 2f)
            val innerR = minDim * 0.135f
            val outerRPrimary = minDim * 0.455f
            val outerRSecondary = minDim * 0.39f
            val rayStroke = 1.6.dp.toPx()

            for (i in 0 until 12) {
                val angleRad = (i * 30.0) * PI / 180.0
                val isPrimary = i % 2 == 0
                val outerR = if (isPrimary) outerRPrimary else outerRSecondary
                val start = Offset(
                    x = center.x + (cos(angleRad) * innerR).toFloat(),
                    y = center.y + (sin(angleRad) * innerR).toFloat(),
                )
                val end = Offset(
                    x = center.x + (cos(angleRad) * outerR).toFloat(),
                    y = center.y + (sin(angleRad) * outerR).toFloat(),
                )
                drawLine(
                    color = if (isPrimary) rayPrimaryColor else raySecondaryColor,
                    start = start,
                    end = end,
                    strokeWidth = rayStroke,
                    cap = StrokeCap.Round,
                )
            }

            drawCircle(
                color = haloRingColor,
                radius = minDim * 0.335f,
                center = center,
                style = Stroke(width = 1.15.dp.toPx()),
            )
        }

        // 6 blooming album-art petals spaced evenly every 60° around the central Sun Shuffle heart.
        val anglesDeg = listOf(-90.0, -30.0, 30.0, 90.0, 150.0, -150.0)
        anglesDeg.forEachIndexed { idx, deg ->
            songsToShow.getOrNull(idx)?.let { song ->
                val rad = deg * PI / 180.0
                val shape = if (idx % 2 == 0) flowerPetalShape else cloverPetalShape
                CosmicOrbitalArtTile(
                    request = requests[idx],
                    width = petalSize,
                    height = petalSize,
                    offsetX = petalOrbitRadius * cos(rad).toFloat(),
                    offsetY = petalOrbitRadius * sin(rad).toFloat(),
                    rotation = 0f,
                    shape = shape,
                    borderColor = null,
                    moreOptionsLabel = moreOptionsLabel,
                    onClick = { onSongClick(song) },
                    onLongClick = onSongLongClick?.let { { it(song) } },
                )
            }
        }

        // Radiant Sunny Shuffle heart right in the center of the blooming flower.
        FilledIconButton(
            onClick = onPlayShuffled,
            modifier = Modifier
                .align(Alignment.Center)
                .size(86.dp),
            shape = sunHeartShape,
            colors = IconButtonDefaults.filledIconButtonColors(
                containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
            ),
        ) {
            Icon(
                painter = painterResource(R.drawable.rounded_shuffle_24),
                contentDescription = stringResource(R.string.cd_shuffle_play),
                modifier = Modifier.size(34.dp),
            )
        }
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberSunnyBloomTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(700),
                        FontVariation.width(114f),
                        FontVariation.Setting("ROND", 100f),
                        FontVariation.Setting("XTRA", 510f),
                        FontVariation.Setting("YOPQ", 90f),
                        FontVariation.Setting("YTLC", 512f),
                    ),
                ),
            ),
            fontWeight = FontWeight(740),
            fontSize = 36.sp,
            lineHeight = 40.sp,
            letterSpacing = 0.2.sp,
        )
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun PixelCookieHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val titleStyle = rememberPixelCookieTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    val cookie12Shape = remember { MaterialShapes.Cookie12Sided.asShape() }
    val cookie7Shape = remember { MaterialShapes.Cookie7Sided.asShape() }
    val cookie6Shape = remember { MaterialShapes.Cookie6Sided.asShape() }
    val cookie4Shape = remember { MaterialShapes.Cookie4Sided.asShape() }
    val pixelCircleShape = remember { MaterialShapes.PixelCircle.asShape() }

    val crumbPrimary = colors.tertiaryContainer.copy(alpha = 0.55f)
    val crumbMuted = colors.onSurface.copy(alpha = 0.14f)
    val gap = 10.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = HomeSectionHorizontalPadding),
    ) {
        // Playful 8-bit pixel crumbs sprinkled cleanly in open tray corners behind the cookies.
        Canvas(modifier = Modifier.matchParentSize()) {
            val s = 6.dp.toPx()
            val crumbs = listOf(
                Triple(0.45f, 0.36f, crumbPrimary),
                Triple(0.48f, 0.40f, crumbMuted),
                Triple(0.03f, 0.72f, crumbMuted),
                Triple(0.95f, 0.44f, crumbPrimary),
                Triple(0.50f, 0.94f, crumbPrimary),
                Triple(0.53f, 0.90f, crumbMuted),
            )
            crumbs.forEach { (fx, fy, c) ->
                drawRect(
                    color = c,
                    topLeft = Offset(size.width * fx, size.height * fy),
                    size = Size(s, s),
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(gap),
        ) {
            // Top split band: Left = Stacked playful title + subtitle + Cookie7Sided Shuffle button;
            // Right = Giant Hero Cookie12Sided cover.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isWideLayout) 184.dp else 196.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(
                    modifier = Modifier
                        .weight(0.92f)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(
                        modifier = Modifier.clickable(onClick = onOpenDetails),
                        verticalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        Text(
                            text = rawTitle,
                            style = titleStyle,
                            color = colors.onSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = colors.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }

                    FilledIconButton(
                        onClick = onPlayShuffled,
                        modifier = Modifier.size(72.dp),
                        shape = cookie7Shape,
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                            contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
                        ),
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.rounded_shuffle_24),
                            contentDescription = stringResource(R.string.cd_shuffle_play),
                            modifier = Modifier.size(30.dp),
                        )
                    }
                }

                PixelMosaicArtTile(
                    song = songsToShow.getOrNull(0),
                    request = requests.getOrNull(0),
                    shape = cookie12Shape,
                    moreOptionsLabel = moreOptionsLabel,
                    onSongClick = onSongClick,
                    onSongLongClick = onSongLongClick,
                    modifier = Modifier
                        .weight(1.08f)
                        .fillMaxHeight(),
                )
            }

            // Middle row: 3 playful cookie/pixel medallions (PixelCircle + Cookie4Sided + Cookie6Sided)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isWideLayout) 114.dp else 118.dp),
                horizontalArrangement = Arrangement.spacedBy(gap),
            ) {
                PixelMosaicArtTile(
                    song = songsToShow.getOrNull(1),
                    request = requests.getOrNull(1),
                    shape = pixelCircleShape,
                    moreOptionsLabel = moreOptionsLabel,
                    onSongClick = onSongClick,
                    onSongLongClick = onSongLongClick,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
                PixelMosaicArtTile(
                    song = songsToShow.getOrNull(2),
                    request = requests.getOrNull(2),
                    shape = cookie4Shape,
                    moreOptionsLabel = moreOptionsLabel,
                    onSongClick = onSongClick,
                    onSongLongClick = onSongLongClick,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
                PixelMosaicArtTile(
                    song = songsToShow.getOrNull(3),
                    request = requests.getOrNull(3),
                    shape = cookie6Shape,
                    moreOptionsLabel = moreOptionsLabel,
                    onSongClick = onSongClick,
                    onSongLongClick = onSongLongClick,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
            }

            // Bottom row: 2 generous cookie/pixel tiles (Cookie7Sided + PixelCircle)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isWideLayout) 130.dp else 142.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                PixelMosaicArtTile(
                    song = songsToShow.getOrNull(4),
                    request = requests.getOrNull(4),
                    shape = cookie7Shape,
                    moreOptionsLabel = moreOptionsLabel,
                    onSongClick = onSongClick,
                    onSongLongClick = onSongLongClick,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
                PixelMosaicArtTile(
                    song = songsToShow.getOrNull(5),
                    request = requests.getOrNull(5),
                    shape = pixelCircleShape,
                    moreOptionsLabel = moreOptionsLabel,
                    onSongClick = onSongClick,
                    onSongLongClick = onSongLongClick,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                )
            }
        }
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberPixelCookieTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(780),
                        FontVariation.width(102f),
                        FontVariation.Setting("ROND", 100f),
                        FontVariation.Setting("XTRA", 510f),
                        FontVariation.Setting("YOPQ", 92f),
                        FontVariation.Setting("YTLC", 515f),
                    ),
                ),
            ),
            fontWeight = FontWeight(800),
            fontSize = 36.sp,
            lineHeight = 36.sp,
            letterSpacing = (-0.3).sp,
        )
    }
}


@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun HeartGardenHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val titleStyle = rememberHeartGardenTitleStyle()
    val rawTitle = stringResource(R.string.home_your_mix_title)
    val singleLineTitle = remember(rawTitle) {
        rawTitle.replace(Regex("\\s+"), " ").trim()
    }
    val colors = MaterialTheme.colorScheme
    val heartButtonShape = remember { MaterialShapes.Heart.asShape() }

    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Column(
                modifier = Modifier.weight(0.42f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Column(
                    modifier = Modifier.clickable(onClick = onOpenDetails),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = singleLineTitle,
                        style = titleStyle,
                        color = colors.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }

                FilledIconButton(
                    onClick = onPlayShuffled,
                    modifier = Modifier.size(72.dp),
                    shape = heartButtonShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                        contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
                    ),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.rounded_shuffle_24),
                        contentDescription = stringResource(R.string.cd_shuffle_play),
                        modifier = Modifier.size(28.dp),
                    )
                }
            }

            HeartGardenStage(
                songs = songs,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .weight(0.58f)
                    .height(340.dp),
            )
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            // Botanical Heart Garden archway blooms at the top.
            HeartGardenStage(
                songs = songs,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(386.dp),
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Bottom botanical bar: Heart Shuffle button on the left + warm rounded title/subtitle on the right.
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HomeSectionHorizontalPadding),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                FilledIconButton(
                    onClick = onPlayShuffled,
                    modifier = Modifier.size(72.dp),
                    shape = heartButtonShape,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
                        contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
                    ),
                ) {
                    Icon(
                        painter = painterResource(R.drawable.rounded_shuffle_24),
                        contentDescription = stringResource(R.string.cd_shuffle_play),
                        modifier = Modifier.size(28.dp),
                    )
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable(onClick = onOpenDetails),
                    verticalArrangement = Arrangement.spacedBy(3.dp),
                ) {
                    Text(
                        text = singleLineTitle,
                        style = titleStyle,
                        color = colors.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun HeartGardenStage(
    songs: ImmutableList<Song>,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val colors = MaterialTheme.colorScheme
    val moreOptionsLabel = stringResource(R.string.presentation_batch_b_more_options)

    val songsToShow = remember(songs) {
        (songs.take(6) + List(6 - songs.size.coerceAtMost(6)) { null }).toImmutableList()
    }

    val requests = remember(songsToShow) {
        songsToShow.map { song ->
            song?.albumArtUriString?.let {
                ImageRequest.Builder(context)
                    .data(it)
                    .dispatcher(Dispatchers.IO)
                    .crossfade(true)
                    .error(R.drawable.ic_music_placeholder)
                    .build()
            }
        }.toImmutableList()
    }

    // Cohesive all-Heart garden bouquet: 6 Hearts with organic size and tilt hierarchy.
    val heartShape = remember { MaterialShapes.Heart.asShape() }
    val archColor = colors.onSurface.copy(alpha = 0.09f)
    val vineColor = colors.tertiaryContainer.copy(alpha = 0.26f)

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        val w = maxWidth
        val h = maxHeight
        val unit = minOf(w, h)

        // Subtle garden archway trellis + gentle curved vine stems connecting the blooming hearts.
        Canvas(modifier = Modifier.fillMaxSize()) {
            val padX = 20.dp.toPx()
            val topY = 10.dp.toPx()
            val bottomY = size.height - 8.dp.toPx()
            val archW = size.width - padX * 2f
            val archRadius = archW / 2f
            val archPath = Path().apply {
                moveTo(padX, bottomY)
                lineTo(padX, topY + archRadius * 0.65f)
                quadraticTo(padX, topY, size.width / 2f, topY)
                quadraticTo(size.width - padX, topY, size.width - padX, topY + archRadius * 0.65f)
                lineTo(size.width - padX, bottomY)
            }
            drawPath(
                path = archPath,
                color = archColor,
                style = Stroke(width = 1.3.dp.toPx(), cap = StrokeCap.Round),
            )

            val vineStroke = Stroke(width = 1.4.dp.toPx(), cap = StrokeCap.Round)
            val leftVine = Path().apply {
                moveTo(size.width * 0.24f, bottomY - 4.dp.toPx())
                quadraticTo(size.width * 0.14f, size.height * 0.56f, size.width * 0.36f, size.height * 0.34f)
            }
            val rightVine = Path().apply {
                moveTo(size.width * 0.76f, bottomY - 4.dp.toPx())
                quadraticTo(size.width * 0.86f, size.height * 0.54f, size.width * 0.66f, size.height * 0.28f)
            }
            val centerStem = Path().apply {
                moveTo(size.width * 0.50f, bottomY - 4.dp.toPx())
                quadraticTo(size.width * 0.46f, size.height * 0.68f, size.width * 0.52f, size.height * 0.44f)
            }
            drawPath(path = leftVine, color = vineColor, style = vineStroke)
            drawPath(path = rightVine, color = vineColor, style = vineStroke)
            drawPath(path = centerStem, color = vineColor.copy(alpha = 0.18f), style = vineStroke)
        }

        // Slot 0: Hero focal Heart blooming upper-center-left
        songsToShow.getOrNull(0)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[0],
                width = unit * 0.44f,
                height = unit * 0.42f,
                offsetX = -w * 0.14f,
                offsetY = -h * 0.18f,
                rotation = -6f,
                shape = heartShape,
                borderColor = colors.background,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Slot 1: Medium Heart blooming upper-right
        songsToShow.getOrNull(1)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[1],
                width = unit * 0.30f,
                height = unit * 0.29f,
                offsetX = w * 0.27f,
                offsetY = -h * 0.24f,
                rotation = 10f,
                shape = heartShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Slot 2: Medium Heart blooming middle-right
        songsToShow.getOrNull(2)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[2],
                width = unit * 0.27f,
                height = unit * 0.26f,
                offsetX = w * 0.30f,
                offsetY = h * 0.08f,
                rotation = 6f,
                shape = heartShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Slot 3: Medium Heart blooming lower-left
        songsToShow.getOrNull(3)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[3],
                width = unit * 0.29f,
                height = unit * 0.28f,
                offsetX = -w * 0.30f,
                offsetY = h * 0.18f,
                rotation = -12f,
                shape = heartShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Slot 4: Companion Heart blooming lower-center
        songsToShow.getOrNull(4)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[4],
                width = unit * 0.31f,
                height = unit * 0.30f,
                offsetX = w * 0.01f,
                offsetY = h * 0.25f,
                rotation = 4f,
                shape = heartShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }

        // Slot 5: Small accent bud Heart blooming bottom-right
        songsToShow.getOrNull(5)?.let { song ->
            CosmicOrbitalArtTile(
                request = requests[5],
                width = unit * 0.21f,
                height = unit * 0.20f,
                offsetX = w * 0.31f,
                offsetY = h * 0.35f,
                rotation = -10f,
                shape = heartShape,
                borderColor = null,
                moreOptionsLabel = moreOptionsLabel,
                onClick = { onSongClick(song) },
                onLongClick = onSongLongClick?.let { { it(song) } },
            )
        }
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberHeartGardenTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(660),
                        FontVariation.width(116f),
                        FontVariation.Setting("ROND", 100f),
                        FontVariation.Setting("XTRA", 515f),
                        FontVariation.Setting("YOPQ", 88f),
                        FontVariation.Setting("YTLC", 515f),
                    ),
                ),
            ),
            fontWeight = FontWeight(700),
            fontSize = 35.sp,
            lineHeight = 38.sp,
            letterSpacing = 0.2.sp,
        )
    }
}

@Composable
private fun ClassicCollageHeroSection(
    songs: ImmutableList<Song>,
    subtitle: String,
    pattern: CollagePattern,
    isShuffleEnabled: Boolean,
    isWideLayout: Boolean,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    onSongClick: (Song) -> Unit,
    onSongLongClick: ((Song) -> Unit)?,
    modifier: Modifier = Modifier,
) {
    if (isWideLayout) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = HomeSectionHorizontalPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(modifier = Modifier.weight(0.46f)) {
                YourMixHeader(
                    song = subtitle,
                    isShuffleEnabled = isShuffleEnabled,
                    onOpenDetails = onOpenDetails,
                    onPlayShuffled = onPlayShuffled,
                    horizontalPadding = 0.dp,
                )
            }
            Box(modifier = Modifier.weight(0.54f)) {
                AlbumArtCollage(
                    modifier = Modifier.fillMaxWidth(),
                    songs = songs,
                    padding = 0.dp,
                    height = 290.dp,
                    pattern = pattern,
                    onSongLongClick = onSongLongClick,
                    onSongClick = onSongClick,
                )
            }
        }
    } else {
        Column(modifier = modifier.fillMaxWidth()) {
            YourMixHeader(
                song = subtitle,
                isShuffleEnabled = isShuffleEnabled,
                onOpenDetails = onOpenDetails,
                onPlayShuffled = onPlayShuffled,
                horizontalPadding = HomeSectionHorizontalPadding,
            )
            AlbumArtCollage(
                modifier = Modifier.fillMaxWidth(),
                songs = songs,
                padding = HomeSectionHorizontalPadding,
                height = 400.dp,
                pattern = pattern,
                onSongClick = onSongClick,
                onSongLongClick = onSongLongClick,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun YourMixHeader(
    song: String,
    isShuffleEnabled: Boolean = false,
    onOpenDetails: () -> Unit,
    onPlayShuffled: () -> Unit,
    horizontalPadding: Dp = HomeSectionHorizontalPadding,
) {
    val buttonCorners = 68.dp
    val colors = MaterialTheme.colorScheme
    val titleStyle = rememberYourMixTitleStyle()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(256.dp)
            .padding(horizontal = horizontalPadding),
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .clickable(onClick = onOpenDetails),
        ) {
            Text(
                text = stringResource(R.string.home_your_mix_title),
                style = titleStyle,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = song,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            )
        }
        LargeExtendedFloatingActionButton(
            modifier = Modifier.align(Alignment.BottomEnd),
            onClick = onPlayShuffled,
            containerColor = if (isShuffleEnabled) colors.primary else colors.tertiaryContainer,
            contentColor = if (isShuffleEnabled) colors.onPrimary else colors.onTertiaryContainer,
            shape = AbsoluteSmoothCornerShape(
                cornerRadiusTL = buttonCorners,
                smoothnessAsPercentTR = 60,
                cornerRadiusBR = buttonCorners,
                smoothnessAsPercentTL = 60,
                cornerRadiusBL = buttonCorners,
                smoothnessAsPercentBR = 60,
                cornerRadiusTR = buttonCorners,
                smoothnessAsPercentBL = 60,
            ),
        ) {
            Icon(
                painter = painterResource(R.drawable.rounded_shuffle_24),
                contentDescription = stringResource(R.string.cd_shuffle_play),
                modifier = Modifier.size(36.dp),
            )
        }
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberYourMixTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(636),
                        FontVariation.width(152f),
                        FontVariation.Setting("ROND", 50f),
                        FontVariation.Setting("XTRA", 520f),
                        FontVariation.Setting("YOPQ", 90f),
                        FontVariation.Setting("YTLC", 505f),
                    ),
                ),
            ),
            fontWeight = FontWeight(760),
            fontSize = 64.sp,
            lineHeight = 62.sp,
        )
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberCosmicSwirlTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(600),
                        FontVariation.width(124f),
                        FontVariation.Setting("ROND", 100f),
                        FontVariation.Setting("XTRA", 520f),
                        FontVariation.Setting("YOPQ", 90f),
                        FontVariation.Setting("YTLC", 510f),
                    ),
                ),
            ),
            fontWeight = FontWeight(680),
            fontSize = 38.sp,
            lineHeight = 42.sp,
            letterSpacing = 0.6.sp,
        )
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberHoneycombTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(740),
                        FontVariation.width(104f),
                        FontVariation.Setting("ROND", 65f),
                        FontVariation.Setting("XTRA", 500f),
                        FontVariation.Setting("YOPQ", 90f),
                        FontVariation.Setting("YTLC", 505f),
                    ),
                ),
            ),
            fontWeight = FontWeight(780),
            fontSize = 32.sp,
            lineHeight = 36.sp,
            letterSpacing = (-0.2).sp,
        )
    }
}

@OptIn(ExperimentalTextApi::class)
@Composable
private fun rememberVinylStackTitleStyle(): TextStyle {
    return remember {
        TextStyle(
            fontFamily = FontFamily(
                Font(
                    resId = R.font.gflex_variable,
                    variationSettings = FontVariation.Settings(
                        FontVariation.weight(800),
                        FontVariation.width(86f),
                        FontVariation.Setting("ROND", 15f),
                        FontVariation.Setting("XTRA", 460f),
                        FontVariation.Setting("YOPQ", 95f),
                        FontVariation.Setting("YTLC", 500f),
                    ),
                ),
            ),
            fontWeight = FontWeight(820),
            fontSize = 38.sp,
            lineHeight = 40.sp,
            letterSpacing = (-0.8).sp,
        )
    }
}

@Stable
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun buildCollageConfigs(
    pattern: CollagePattern,
    min: Dp,
    boxMaxHeight: Dp
): List<Config> = when (pattern) {
    CollagePattern.COSMIC_SWIRL -> cosmicSwirlConfigs(min, boxMaxHeight)
    CollagePattern.HONEYCOMB_GROOVE -> honeycombGrooveConfigs(min, boxMaxHeight)
    CollagePattern.VINYL_STACK -> vinylStackConfigs(min, boxMaxHeight)
    CollagePattern.PIXEL_MOSAIC -> pixelMosaicConfigs(min, boxMaxHeight)
    CollagePattern.STARDUST_SCATTER -> stardustScatterConfigs(min, boxMaxHeight)
    CollagePattern.SOFT_ORBIT -> softOrbitConfigs(min, boxMaxHeight)
    CollagePattern.ARROW_FANFARE -> arrowFanfareConfigs(min, boxMaxHeight)
    CollagePattern.SUNNY_BLOOM -> sunnyBloomConfigs(min, boxMaxHeight)
    CollagePattern.PIXEL_COOKIE -> pixelCookieConfigs(min, boxMaxHeight)
    CollagePattern.HEART_GARDEN -> heartGardenConfigs(min, boxMaxHeight)
}

/**
 * Fits a [RoundedPolygon] into the outline size with uniform scaling and centres it, so wide tiles
 * keep the polygon's proportions instead of stretching it. The polygon path and its bounds are
 * computed once; each outline transforms a copy.
 */
private class MaterialPolygonShape(
    polygon: RoundedPolygon,
    rotationDegrees: Float = 0f,
) : Shape {
    private val basePath: android.graphics.Path = polygon.toPath().apply {
        if (rotationDegrees != 0f) {
            val preBounds = RectF()
            computeBounds(preBounds, true)
            val rotMatrix = Matrix()
            rotMatrix.postRotate(rotationDegrees, preBounds.centerX(), preBounds.centerY())
            transform(rotMatrix)
        }
    }
    private val bounds = RectF().also { basePath.computeBounds(it, true) }

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val androidPath = android.graphics.Path(basePath)
        val sourceWidth = bounds.width()
        val sourceHeight = bounds.height()
        if (sourceWidth > 0f && sourceHeight > 0f) {
            val matrix = Matrix()
            matrix.postTranslate(-bounds.left, -bounds.top)
            val scale = minOf(size.width / sourceWidth, size.height / sourceHeight)
            matrix.postScale(scale, scale)
            matrix.postTranslate(
                (size.width - sourceWidth * scale) / 2f,
                (size.height - sourceHeight * scale) / 2f,
            )
            androidPath.transform(matrix)
        }

        return Outline.Generic(androidPath.asComposePath())
    }
}

private fun RoundedPolygon.asShape(rotationDegrees: Float = 0f): Shape =
    MaterialPolygonShape(this, rotationDegrees)

/** Orbital swirl fallback config if AlbumArtCollage is rendered directly. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private fun cosmicSwirlConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.56f, width = min * 0.56f, height = min * 0.56f, align = Alignment.Center, rot = 0f, shape = MaterialShapes.Sunny.asShape(), offsetX = 0.dp, offsetY = 6.dp),
    Config(size = min * 0.36f, width = min * 0.24f, height = min * 0.38f, align = Alignment.TopStart, rot = 42f, shape = RoundedCornerShape(percent = 50), offsetX = 12.dp, offsetY = 4.dp),
    Config(size = min * 0.22f, width = min * 0.22f, height = min * 0.22f, align = Alignment.TopEnd, rot = 0f, shape = CircleShape, offsetX = (-14).dp, offsetY = 10.dp),
    Config(size = min * 0.30f, width = min * 0.30f, height = min * 0.30f, align = Alignment.BottomStart, rot = 0f, shape = MaterialShapes.PuffyDiamond.asShape(), offsetX = 8.dp, offsetY = (-8).dp),
    Config(size = min * 0.26f, width = min * 0.26f, height = min * 0.26f, align = Alignment.TopEnd, rot = 0f, shape = CircleShape, offsetX = (-6).dp, offsetY = (-10).dp),
    Config(size = min * 0.30f, width = min * 0.30f, height = min * 0.30f, align = Alignment.BottomEnd, rot = -12f, shape = MaterialShapes.Clover4Leaf.asShape(), offsetX = (-24).dp, offsetY = (-4).dp),
)

/** Hexagon-themed organic layout with rounded stars and mixed shapes. */
private fun honeycombGrooveConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.7f, width = min * 0.7f, height = min * 0.7f, align = Alignment.Center, rot = 0f, shape = RoundedStarShape(sides = 6, curve = 0.05, rotation = 0f), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.35f, width = min * 0.22f, height = min * 0.22f, align = Alignment.TopEnd, rot = 15f, shape = RoundedCornerShape(16.dp), offsetX = -(300.dp * 0.03f), offsetY = (boxMaxHeight * 0.04f)),
    Config(size = min * 0.3f, width = min * 0.18f, height = min * 0.18f, align = Alignment.BottomStart, rot = 0f, shape = CircleShape, offsetX = (300.dp * 0.04f), offsetY = -(boxMaxHeight * 0.04f)),
    Config(size = min * 0.55f, width = min * 0.55f, height = min * 0.55f, align = Alignment.BottomStart, rot = -10f, shape = RoundedStarShape(sides = 6, curve = 0.05, rotation = 30f), offsetX = (300.dp * 0.02f), offsetY = -(boxMaxHeight * 0.02f)),
    Config(size = min * 0.55f, width = min * 0.42f, height = min * 0.55f, align = Alignment.TopEnd, rot = 30f, shape = RoundedCornerShape(percent = 50), offsetX = -(300.dp * 0.06f), offsetY = (boxMaxHeight * 0.03f))
)

/** Cascading discs / record-inspired circles. */
private fun vinylStackConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.55f, width = min * 0.55f, height = min * 0.55f, align = Alignment.CenterStart, rot = 0f, shape = CircleShape, offsetX = (300.dp * 0.02f), offsetY = 0.dp),
    Config(size = min * 0.38f, width = min * 0.38f, height = min * 0.38f, align = Alignment.CenterEnd, rot = 0f, shape = CircleShape, offsetX = -(300.dp * 0.04f), offsetY = -(boxMaxHeight * 0.08f)),
    Config(size = min * 0.0f, width = min * 0.15f, height = min * 0.15f, align = Alignment.TopEnd, rot = -45f, shape = RoundedCornerShape(percent = 50), offsetX = -(300.dp * 0.02f), offsetY = (boxMaxHeight * 0.43f)),
    Config(size = min * 0.5f, width = min * 0.5f, height = min * 0.5f, align = Alignment.Center, rot = 0f, shape = CircleShape, offsetX = 70.dp, offsetY = -(boxMaxHeight * 0.02f)),
    Config(size = min * 0.35f, width = min * 0.35f, height = min * 0.35f, align = Alignment.BottomStart, rot = 0f, shape = RoundedStarShape(sides = 8, curve = 0.06, rotation = 22f), offsetX = (300.dp * 0.05f), offsetY = -(boxMaxHeight * 0.03f))
)

/** Grid-like arrangement of tilted rounded rectangles. */
private fun pixelMosaicConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.65f, width = min * 0.42f, height = min * 0.65f, align = Alignment.TopStart, rot = 0f, shape = RoundedCornerShape(24.dp), offsetX = (300.dp * 0.03f), offsetY = (boxMaxHeight * 0.02f)),
    Config(size = min * 0.45f, width = min * 0.52f, height = min * 0.42f, align = Alignment.TopEnd, rot = 8f, shape = RoundedCornerShape(20.dp), offsetX = -(300.dp * 0.04f), offsetY = (boxMaxHeight * 0.06f)),
    Config(size = min * 0.1f, width = min * 0.52f, height = min * 0.12f, align = Alignment.BottomEnd, rot = -5f, shape = RoundedCornerShape(12.dp), offsetX = -(300.dp * 0.06f), offsetY = -(boxMaxHeight * 0.05f)),
    Config(size = min * 0.55f, width = min * 0.42f, height = min * 0.52f, align = Alignment.BottomEnd, rot = -12f, shape = RoundedCornerShape(28.dp), offsetX = -(300.dp * 0.02f), offsetY = -(boxMaxHeight * 0.02f)),
    Config(size = min * 0.4f, width = min * 0.50f, height = min * 0.48f, align = Alignment.TopStart, rot = 5f, shape = RoundedCornerShape(16.dp), offsetX = (300.dp * 0.04f), offsetY = (boxMaxHeight * 0.04f))
)

/** Star-heavy whimsical arrangement with mixed star variants. */
private fun stardustScatterConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.65f, width = min * 0.65f, height = min * 0.65f, align = Alignment.Center, rot = 10f, shape = RoundedStarShape(sides = 5, curve = 0.12, rotation = 0f), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.37f, width = min * 0.22f, height = min * 0.22f, align = Alignment.TopStart, rot = 0f, shape = CircleShape, offsetX = (300.dp * 0.04f), offsetY = (boxMaxHeight * 0.03f)),
    Config(size = min * 0.36f, width = min * 0.26f, height = min * 0.26f, align = Alignment.BottomEnd, rot = 0f, shape = RoundedStarShape(sides = 4, curve = 0.18, rotation = 45f), offsetX = -(300.dp * 0.06f), offsetY = (boxMaxHeight * 0.00f)),
    Config(size = min * 0.5f, width = min * 0.5f, height = min * 0.5f, align = Alignment.CenterEnd, rot = -15f, shape = RoundedStarShape(sides = 8, curve = 0.04, rotation = 0f), offsetX = -(300.dp * 0.04f), offsetY = 0.dp),
    Config(size = min * 0.5f, width = min * 0.5f, height = min * 0.42f, align = Alignment.BottomStart, rot = 25f, shape = RoundedCornerShape(percent = 50), offsetX = (300.dp * 0.06f), offsetY = -(boxMaxHeight * 0.03f))
)

/** Soft rounded pieces that feel like artwork drifting in a calm orbit. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private fun softOrbitConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.34f, width = min * 0.34f, height = min * 0.34f, align = Alignment.TopStart, rot = 0f, shape = MaterialShapes.Puffy.asShape(), offsetX = 10.dp, offsetY = 4.dp),
    Config(size = min * 0.46f, width = min * 0.46f, height = min * 0.28f, align = Alignment.TopEnd, rot = 0f, shape = MaterialShapes.Bun.asShape(), offsetX = (-10).dp, offsetY = 10.dp),
    Config(size = min * 0.42f, width = min * 0.42f, height = min * 0.42f, align = Alignment.BottomCenter, rot = 0f, shape = MaterialShapes.Ghostish.asShape(), offsetX = 0.dp, offsetY = (-6).dp),
    Config(size = min * 0.50f, width = min * 0.50f, height = min * 0.20f, align = Alignment.TopStart, rot = 0f, shape = MaterialShapes.Pill.asShape(), offsetX = 8.dp, offsetY = 4.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.TopEnd, rot = 0f, shape = MaterialShapes.PuffyDiamond.asShape(), offsetX = (-12).dp, offsetY = 0.dp),
    Config(size = min * 0.54f, width = min * 0.54f, height = min * 0.18f, align = Alignment.BottomCenter, rot = 0f, shape = MaterialShapes.Oval.asShape(), offsetX = 0.dp, offsetY = (-2).dp),
)

/** Directional shapes with a musical "sweep" from left to right. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private fun arrowFanfareConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.44f, width = min * 0.44f, height = min * 0.32f, align = Alignment.TopStart, rot = 0f, shape = MaterialShapes.Arrow.asShape(), offsetX = 8.dp, offsetY = 6.dp),
    Config(size = min * 0.36f, width = min * 0.36f, height = min * 0.36f, align = Alignment.TopEnd, rot = 0f, shape = MaterialShapes.Fan.asShape(), offsetX = (-12).dp, offsetY = 4.dp),
    Config(size = min * 0.54f, width = min * 0.54f, height = min * 0.20f, align = Alignment.BottomCenter, rot = 0f, shape = MaterialShapes.Slanted.asShape(), offsetX = 0.dp, offsetY = (-8).dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.CenterStart, rot = 0f, shape = MaterialShapes.Gem.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.22f, align = Alignment.CenterEnd, rot = 0f, shape = MaterialShapes.Arch.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.Center, rot = 0f, shape = MaterialShapes.Triangle.asShape(), offsetX = 0.dp, offsetY = 0.dp),
)

/** Bright radial accents, but balanced with softer silhouettes so it does not become noisy. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private fun sunnyBloomConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.34f, width = min * 0.34f, height = min * 0.34f, align = Alignment.TopStart, rot = 0f, shape = MaterialShapes.Sunny.asShape(), offsetX = 8.dp, offsetY = 2.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.TopEnd, rot = 0f, shape = MaterialShapes.Flower.asShape(), offsetX = (-12).dp, offsetY = 6.dp),
    Config(size = min * 0.44f, width = min * 0.44f, height = min * 0.44f, align = Alignment.BottomCenter, rot = 0f, shape = MaterialShapes.SoftBurst.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.TopStart, rot = 0f, shape = MaterialShapes.Clover4Leaf.asShape(), offsetX = 8.dp, offsetY = 0.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.TopEnd, rot = 0f, shape = MaterialShapes.Boom.asShape(), offsetX = (-8).dp, offsetY = 0.dp),
    Config(size = min * 0.50f, width = min * 0.50f, height = min * 0.18f, align = Alignment.BottomCenter, rot = 0f, shape = MaterialShapes.ClamShell.asShape(), offsetX = 0.dp, offsetY = (-2).dp),
)

/** Pixelated and cookie-like shapes for a crisp, playful grid that differs from Pixel Mosaic. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private fun pixelCookieConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.36f, width = min * 0.36f, height = min * 0.36f, align = Alignment.TopStart, rot = 0f, shape = MaterialShapes.PixelCircle.asShape(), offsetX = 8.dp, offsetY = 4.dp),
    Config(size = min * 0.34f, width = min * 0.34f, height = min * 0.34f, align = Alignment.TopEnd, rot = 0f, shape = MaterialShapes.Cookie4Sided.asShape(), offsetX = (-10).dp, offsetY = 8.dp),
    Config(size = min * 0.40f, width = min * 0.40f, height = min * 0.40f, align = Alignment.BottomCenter, rot = 0f, shape = MaterialShapes.PixelTriangle.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.CenterStart, rot = 0f, shape = MaterialShapes.Cookie7Sided.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.CenterEnd, rot = 0f, shape = MaterialShapes.Cookie12Sided.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.32f, width = min * 0.32f, height = min * 0.32f, align = Alignment.Center, rot = 0f, shape = MaterialShapes.Cookie6Sided.asShape(), offsetX = 0.dp, offsetY = 0.dp),
)

/** Friendly, rounded motifs with hearts and clovers arranged like a small garden. */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
private fun heartGardenConfigs(min: Dp, boxMaxHeight: Dp): List<Config> = listOf(
    Config(size = min * 0.36f, width = min * 0.36f, height = min * 0.34f, align = Alignment.TopStart, rot = 0f, shape = MaterialShapes.Heart.asShape(), offsetX = 8.dp, offsetY = 4.dp),
    Config(size = min * 0.34f, width = min * 0.34f, height = min * 0.34f, align = Alignment.TopEnd, rot = 0f, shape = MaterialShapes.Clover8Leaf.asShape(), offsetX = (-10).dp, offsetY = 4.dp),
    Config(size = min * 0.54f, width = min * 0.54f, height = min * 0.20f, align = Alignment.BottomCenter, rot = 0f, shape = MaterialShapes.SemiCircle.asShape(), offsetX = 0.dp, offsetY = (-2).dp),
    Config(size = min * 0.30f, width = min * 0.30f, height = min * 0.24f, align = Alignment.CenterStart, rot = 0f, shape = MaterialShapes.ClamShell.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.30f, width = min * 0.30f, height = min * 0.18f, align = Alignment.CenterEnd, rot = 0f, shape = MaterialShapes.Oval.asShape(), offsetX = 0.dp, offsetY = 0.dp),
    Config(size = min * 0.30f, width = min * 0.30f, height = min * 0.30f, align = Alignment.Center, rot = 0f, shape = MaterialShapes.Diamond.asShape(), offsetX = 0.dp, offsetY = 0.dp),
)
