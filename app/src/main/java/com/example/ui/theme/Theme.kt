package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp

private fun KlonLabPalette.toMaterialColorScheme(): ColorScheme {
    return if (isDark) {
        darkColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = textPrimary,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = textPrimary,
            tertiary = tertiary,
            onTertiary = onPrimary,
            tertiaryContainer = tertiaryContainer,
            onTertiaryContainer = textPrimary,
            background = background,
            onBackground = textPrimary,
            surface = cardSurface,
            onSurface = textPrimary,
            surfaceVariant = frostSurface,
            onSurfaceVariant = textSecondary,
            surfaceContainerLowest = cardSurface,
            surfaceContainerLow = background,
            surfaceContainer = frostSurface,
            surfaceContainerHigh = chamber,
            outline = border,
            outlineVariant = border,
            error = alert,
            onError = onPrimary,
            errorContainer = alertContainer,
            onErrorContainer = textPrimary
        )
    } else {
        lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = primary,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = secondaryContainer,
            onSecondaryContainer = textPrimary,
            tertiary = tertiary,
            onTertiary = onPrimary,
            tertiaryContainer = tertiaryContainer,
            onTertiaryContainer = tertiary,
            background = background,
            onBackground = textPrimary,
            surface = cardSurface,
            onSurface = textPrimary,
            surfaceVariant = frostSurface,
            onSurfaceVariant = textSecondary,
            surfaceContainerLowest = cardSurface,
            surfaceContainerLow = background,
            surfaceContainer = frostSurface,
            surfaceContainerHigh = chamber,
            outline = border,
            outlineVariant = border,
            error = alert,
            onError = onPrimary,
            errorContainer = alertContainer,
            onErrorContainer = alert
        )
    }
}

private val KlonLabShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun KlonLabTheme(
    themeId: AppThemeId = AppThemeId.KLONLAB_COBALT,
    content: @Composable () -> Unit
) {
    val palette = remember(themeId) { paletteForTheme(themeId) }
    val colorScheme = remember(palette) { palette.toMaterialColorScheme() }

    CompositionLocalProvider(LocalKlonLabPalette provides palette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = KlonLabShapes,
            content = content
        )
    }
}
