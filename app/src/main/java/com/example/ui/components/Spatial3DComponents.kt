package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material.icons.outlined.PauseCircle
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.data.HeroAngle
import com.example.data.ShoeEdition
import com.example.ui.theme.LocalStudioColors
import com.example.ui.theme.SplineSansMonoFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun StudioShoeImage(
    @DrawableRes localDrawable: Int,
    remoteUrl: String?,
    contentDescription: String,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
) {
    if (remoteUrl != null) {
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(remoteUrl)
                .crossfade(true)
                .build(),
            placeholder = painterResource(id = localDrawable),
            error = painterResource(id = localDrawable),
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    } else {
        Image(
            painter = painterResource(id = localDrawable),
            contentDescription = contentDescription,
            contentScale = contentScale,
            modifier = modifier
        )
    }
}

@Composable
fun StudioMonoBadge(
    text: String,
    modifier: Modifier = Modifier,
    isAccent: Boolean = false,
    isError: Boolean = false
) {
    val studioColors = LocalStudioColors.current
    val containerColor = when {
        isError -> MaterialTheme.colorScheme.errorContainer
        isAccent -> studioColors.accentYellow
        else -> MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.94f)
    }
    val contentColor = when {
        isError -> MaterialTheme.colorScheme.onErrorContainer
        isAccent -> studioColors.onAccentYellow
        else -> MaterialTheme.colorScheme.onSurface
    }
    val borderColor = when {
        isError -> MaterialTheme.colorScheme.error.copy(alpha = 0.35f)
        isAccent -> studioColors.charcoal.copy(alpha = 0.25f)
        else -> studioColors.cardBorder
    }

    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = containerColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = SplineSansMonoFontFamily,
                fontWeight = FontWeight.SemiBold
            ),
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        )
    }
}

@Composable
fun ColorSwatchRow(
    swatches: List<Color>,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        swatches.forEach { swatch ->
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(swatch)
                    .border(1.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
            )
        }
    }
}

/**
 * Interactive 3D Perspective Stage simulating a spatial 3D website sneaker showcase.
 * Supports touch-drag 3D tilting, optional smooth auto-orbit, parallax floating badges,
 * dynamic studio floor shadow, and live specular sheen.
 */
@Composable
fun Interactive3DShowcaseStage(
    @DrawableRes localDrawable: Int,
    remoteUrl: String?,
    imageDescription: String,
    badgeText: String,
    title: String,
    subtitle: String,
    priceText: String,
    autoOrbitEnabled: Boolean,
    onToggleAutoOrbit: () -> Unit,
    selectedAngle: HeroAngle? = null,
    onSelectAngle: ((HeroAngle) -> Unit)? = null,
    onPrimaryAction: (() -> Unit)? = null,
    primaryActionLabel: String = "Size & Commission",
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current

    var isDragging by remember { mutableStateOf(false) }
    var dragRotX by remember { mutableFloatStateOf(0f) }
    var dragRotY by remember { mutableFloatStateOf(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "3dOrbit")
    val orbitPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "orbitPhase"
    )
    val floatBob by infiniteTransition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatBob"
    )

    val targetRotX = when {
        isDragging -> dragRotX
        autoOrbitEnabled -> sin(orbitPhase) * 6.5f
        else -> 0f
    }
    val targetRotY = when {
        isDragging -> dragRotY
        autoOrbitEnabled -> cos(orbitPhase) * 11f
        else -> 0f
    }

    val animatedRotX by animateFloatAsState(
        targetValue = targetRotX,
        animationSpec = spring(
            dampingRatio = if (isDragging) Spring.DampingRatioNoBouncy else Spring.DampingRatioMediumBouncy,
            stiffness = if (isDragging) Spring.StiffnessHigh else Spring.StiffnessLow
        ),
        label = "rotX"
    )
    val animatedRotY by animateFloatAsState(
        targetValue = targetRotY,
        animationSpec = spring(
            dampingRatio = if (isDragging) Spring.DampingRatioNoBouncy else Spring.DampingRatioMediumBouncy,
            stiffness = if (isDragging) Spring.StiffnessHigh else Spring.StiffnessLow
        ),
        label = "rotY"
    )

    val cardBorderColor = studioColors.cardBorder

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 3D Stage Container
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surfaceContainerLowest,
                            MaterialTheme.colorScheme.surfaceContainer
                        )
                    )
                )
                .border(1.dp, cardBorderColor, RoundedCornerShape(24.dp))
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = {
                            isDragging = true
                        },
                        onDragEnd = {
                            isDragging = false
                            dragRotX = 0f
                            dragRotY = 0f
                        },
                        onDragCancel = {
                            isDragging = false
                            dragRotX = 0f
                            dragRotY = 0f
                        },
                        onDrag = { change, dragAmount ->
                            change.consume()
                            dragRotY = (dragRotY + dragAmount.x * 0.18f).coerceIn(-22f, 22f)
                            dragRotX = (dragRotX - dragAmount.y * 0.16f).coerceIn(-16f, 16f)
                        }
                    )
                }
                .padding(14.dp)
        ) {
            // Subtle architectural studio perspective grid behind the 3D shoe card
            val gridLineColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)
            Canvas(
                modifier = Modifier
                    .matchParentSize()
                    .graphicsLayer {
                        translationX = -animatedRotY * 1.4f
                        translationY = animatedRotX * 1.2f
                    }
            ) {
                val step = 36.dp.toPx()
                var x = 0f
                while (x < size.width) {
                    drawLine(gridLineColor, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
                    x += step
                }
                var y = 0f
                while (y < size.height) {
                    drawLine(gridLineColor, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
                    y += step
                }
            }

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Top 3D Control Telemetry Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.92f),
                        border = BorderStroke(1.dp, cardBorderColor)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.ViewInAr,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "DRAG 3D · ${animatedRotY.roundToInt()}° / ${animatedRotX.roundToInt()}°",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable(onClick = onToggleAutoOrbit)
                            .testTag("toggle_3d_orbit"),
                        shape = CircleShape,
                        color = if (autoOrbitEnabled) studioColors.accentYellow else MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, studioColors.charcoal.copy(alpha = 0.25f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = if (autoOrbitEnabled) Icons.Outlined.PauseCircle else Icons.Outlined.PlayCircle,
                                contentDescription = if (autoOrbitEnabled) "Pause 3D orbit" else "Play 3D orbit",
                                tint = if (autoOrbitEnabled) studioColors.onAccentYellow else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = if (autoOrbitEnabled) "ORBIT ON" else "ORBIT OFF",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = SplineSansMonoFontFamily,
                                    fontWeight = FontWeight.SemiBold
                                ),
                                color = if (autoOrbitEnabled) studioColors.onAccentYellow else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // 3D Floating Shoe Viewport
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp)
                ) {
                    // Reactive 3D Pedestal Shadow below card
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(top = 8.dp)
                            .fillMaxWidth(0.84f)
                            .height(22.dp)
                            .graphicsLayer {
                                translationX = -animatedRotY * 2.2f
                                translationY = 12.dp.toPx()
                                scaleX = 1f - (kotlin.math.abs(animatedRotY) / 140f)
                                alpha = 0.28f
                            }
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(Color.Black, Color.Transparent)
                                ),
                                shape = CircleShape
                            )
                    )

                    // Main Tilting 3D Product Frame
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .graphicsLayer {
                                rotationX = animatedRotX
                                rotationY = animatedRotY
                                translationY = if (autoOrbitEnabled && !isDragging) floatBob else 0f
                                cameraDistance = 14f * density
                            }
                            .clip(RoundedCornerShape(18.dp))
                            .border(1.5.dp, studioColors.charcoal.copy(alpha = 0.2f), RoundedCornerShape(18.dp))
                    ) {
                        StudioShoeImage(
                            localDrawable = localDrawable,
                            remoteUrl = remoteUrl,
                            contentDescription = imageDescription,
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    scaleX = 1.04f
                                    scaleY = 1.04f
                                    translationX = animatedRotY * 0.9f
                                    translationY = -animatedRotX * 0.9f
                                }
                        )

                        // Dynamic specular sheen overlay reacting to 3D tilt angle
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(
                                            Color.Transparent,
                                            Color.White.copy(alpha = 0.16f),
                                            Color.Transparent
                                        ),
                                        start = Offset(
                                            x = 200f + animatedRotY * 18f,
                                            y = 0f + animatedRotX * 14f
                                        ),
                                        end = Offset(
                                            x = 700f + animatedRotY * 24f,
                                            y = 550f + animatedRotX * 18f
                                        )
                                    )
                                )
                        )

                        // Foreground Parallax Floating Edition Badge
                        StudioMonoBadge(
                            text = badgeText,
                            isAccent = true,
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp)
                                .offset {
                                    IntOffset(
                                        x = (animatedRotY * 1.1f).roundToInt(),
                                        y = (-animatedRotX * 1.1f).roundToInt()
                                    )
                                }
                        )

                        // Optional Angle Switcher Pills inside 3D viewport
                        if (selectedAngle != null && onSelectAngle != null) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.92f),
                                border = BorderStroke(1.dp, cardBorderColor),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(10.dp)
                                    .offset {
                                        IntOffset(
                                            x = (animatedRotY * 0.8f).roundToInt(),
                                            y = (-animatedRotX * 0.8f).roundToInt()
                                        )
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(4.dp),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    HeroAngle.entries.forEach { angle ->
                                        val isSelected = angle == selectedAngle
                                        Box(
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .background(
                                                    if (isSelected) studioColors.accentYellow
                                                    else Color.Transparent
                                                )
                                                .clickable { onSelectAngle(angle) }
                                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                                .testTag("hero_angle_${angle.name.lowercase()}")
                                        ) {
                                            Text(
                                                text = angle.label,
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontFamily = SplineSansMonoFontFamily,
                                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                                ),
                                                color = if (isSelected) studioColors.onAccentYellow else MaterialTheme.colorScheme.onSurface
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Bottom Title + CTA Strip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = priceText,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = SplineSansMonoFontFamily
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    if (onPrimaryAction != null) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = onPrimaryAction,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = studioColors.accentYellow,
                                contentColor = studioColors.onAccentYellow
                            ),
                            border = BorderStroke(1.dp, studioColors.charcoal),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier.testTag("hero_primary_cta")
                        ) {
                            Text(
                                text = primaryActionLabel,
                                style = MaterialTheme.typography.labelMedium
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Spatial3DShoeCard(
    shoe: ShoeEdition,
    onInspectClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val studioColors = LocalStudioColors.current
    val isLowStock = !shoe.isWaitlist && shoe.remainingCount <= 2

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onInspectClick)
            .testTag("shoe_card_${shoe.id.lowercase()}"),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, studioColors.cardBorder),
        tonalElevation = 2.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Layered Image Header with 3D Depth Badges
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
                    .background(MaterialTheme.colorScheme.surfaceContainer)
            ) {
                StudioShoeImage(
                    localDrawable = shoe.localDrawable,
                    remoteUrl = shoe.remoteImageUrl,
                    contentDescription = "${shoe.title} — ${shoe.colorway}",
                    modifier = Modifier.fillMaxSize()
                )

                // Soft studio bottom gradient for legibility
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.28f))
                            )
                        )
                )

                StudioMonoBadge(
                    text = shoe.stockBadge,
                    isAccent = !shoe.isWaitlist,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                )

                StudioMonoBadge(
                    text = shoe.sizeRange,
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                )

                // Floating 3D Inspect indicator pill
                Surface(
                    shape = CircleShape,
                    color = studioColors.charcoal.copy(alpha = 0.85f),
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ViewInAr,
                            contentDescription = null,
                            tint = studioColors.accentYellow,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "3D VIEW",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = SplineSansMonoFontFamily
                            ),
                            color = studioColors.onCharcoal
                        )
                    }
                }
            }

            // Card Content
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = shoe.categoryTag,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = SplineSansMonoFontFamily
                            ),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = shoe.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "$${shoe.priceUsd}",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = SplineSansMonoFontFamily
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Text(
                    text = shoe.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ColorSwatchRow(swatches = shoe.paletteSwatches)
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        shoe.tags.take(2).forEach { tag ->
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.surfaceContainer
                            ) {
                                Text(
                                    text = tag,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = SplineSansMonoFontFamily
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(studioColors.cardBorder)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (shoe.ratingText != null) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                        Text(
                            text = if (isLowStock) "Almost sold out" else shoe.highlightTag,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = SplineSansMonoFontFamily
                            ),
                            color = if (isLowStock) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    if (shoe.order == 1 || shoe.order == 2) {
                        Button(
                            onClick = onInspectClick,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = studioColors.charcoal,
                                contentColor = studioColors.onCharcoal
                            ),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                            modifier = Modifier.testTag("reserve_btn_${shoe.id.lowercase()}")
                        ) {
                            Text(
                                text = "Details & Reserve",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    } else {
                        OutlinedButton(
                            onClick = onInspectClick,
                            shape = CircleShape,
                            border = BorderStroke(1.dp, studioColors.cardBorder),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                            modifier = Modifier.testTag("reserve_btn_${shoe.id.lowercase()}")
                        ) {
                            Text(
                                text = if (shoe.isWaitlist) "Waitlist / Brief" else "Details & Reserve",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}
