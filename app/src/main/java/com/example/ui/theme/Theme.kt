package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class StudioExtendedColors(
    val accentYellow: Color,
    val onAccentYellow: Color,
    val charcoal: Color,
    val onCharcoal: Color,
    val cardBorder: Color,
    val subtleSurface: Color
)

val LocalStudioColors = staticCompositionLocalOf {
    StudioExtendedColors(
        accentYellow = SolarYellow,
        onAccentYellow = DeepOlive,
        charcoal = StudioCharcoal,
        onCharcoal = StudioWhite,
        cardBorder = LightOutlineVariant,
        subtleSurface = LightSurfaceLow
    )
}

private val StudioLightColorScheme = lightColorScheme(
    primary = StudioCharcoal,
    onPrimary = StudioWhite,
    primaryContainer = SolarYellow,
    onPrimaryContainer = DeepOlive,
    secondary = OlivePrimary,
    onSecondary = StudioWhite,
    secondaryContainer = LightSurfaceContainer,
    onSecondaryContainer = LightOnSurface,
    tertiary = LightTertiary,
    onTertiary = StudioWhite,
    tertiaryContainer = LightTertiaryContainer,
    onTertiaryContainer = LightOnTertiaryContainer,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    surfaceContainerLowest = LightSurfaceLowest,
    surfaceContainerLow = LightSurfaceLow,
    surfaceContainer = LightSurfaceContainer,
    surfaceContainerHigh = LightSurfaceHigh,
    surfaceContainerHighest = LightSurfaceHighest,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    error = LightError,
    onError = StudioWhite,
    errorContainer = LightErrorContainer,
    onErrorContainer = LightOnErrorContainer
)

private val StudioDarkColorScheme = darkColorScheme(
    primary = DarkSolarYellow,
    onPrimary = DeepOlive,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkOnSurfaceVariant,
    onSecondary = DarkSurface,
    secondaryContainer = DarkSurfaceHigh,
    onSecondaryContainer = DarkOnSurface,
    tertiary = DarkTertiary,
    onTertiary = LightOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLowest = DarkSurfaceLowest,
    surfaceContainerLow = DarkSurfaceLow,
    surfaceContainer = DarkSurfaceContainer,
    surfaceContainerHigh = DarkSurfaceHigh,
    surfaceContainerHighest = DarkSurfaceHighest,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = DarkError,
    onError = DarkOnError,
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer
)

val StudioShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun CanvasAndTreadTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) StudioDarkColorScheme else StudioLightColorScheme
    val extendedColors = if (darkTheme) {
        StudioExtendedColors(
            accentYellow = DarkSolarYellow,
            onAccentYellow = DeepOlive,
            charcoal = SolarYellow,
            onCharcoal = StudioCharcoal,
            cardBorder = DarkOutlineVariant,
            subtleSurface = DarkSurfaceLow
        )
    } else {
        StudioExtendedColors(
            accentYellow = SolarYellow,
            onAccentYellow = DeepOlive,
            charcoal = StudioCharcoal,
            onCharcoal = StudioWhite,
            cardBorder = LightOutlineVariant,
            subtleSurface = LightSurfaceLow
        )
    }

    CompositionLocalProvider(LocalStudioColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = StudioTypography,
            shapes = StudioShapes,
            content = content
        )
    }
}
