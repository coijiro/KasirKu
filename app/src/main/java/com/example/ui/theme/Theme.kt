package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val KasirLightColorScheme = lightColorScheme(
    primary = Indigo600,
    onPrimary = PureWhite,
    primaryContainer = Indigo50,
    onPrimaryContainer = Indigo800,
    secondary = Indigo500,
    onSecondary = PureWhite,
    secondaryContainer = Indigo100,
    onSecondaryContainer = Indigo900,
    tertiary = Emerald600,
    onTertiary = PureWhite,
    tertiaryContainer = Emerald50,
    onTertiaryContainer = Emerald700,
    error = Rose600,
    onError = PureWhite,
    errorContainer = Rose50,
    onErrorContainer = Rose600,
    background = CanvasMid,
    onBackground = Slate900,
    surface = PureWhite,
    onSurface = Slate900,
    surfaceVariant = Indigo50,
    onSurfaceVariant = Slate700,
    outline = CardBorder,
    outlineVariant = Slate200
)

val KasirShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun KasirCoreTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KasirLightColorScheme,
        typography = KasirTypography,
        shapes = KasirShapes,
        content = content
    )
}
