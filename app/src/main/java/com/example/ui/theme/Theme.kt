package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.microsoft.fluentui.theme.FluentTheme
import com.microsoft.fluentui.theme.ThemeMode

/**
 * Fluent 2 ambient canvas washes provided via [LocalGradientColors].
 */
@Immutable
data class GradientColors(
    val top: Color = Color.Unspecified,
    val bottom: Color = Color.Unspecified,
    val container: Color = Color.Unspecified
)

val LocalGradientColors = staticCompositionLocalOf { GradientColors() }

/**
 * Fluent 2 background surface configuration provided via [LocalBackgroundTheme].
 */
@Immutable
data class BackgroundTheme(
    val color: Color = Color.Unspecified,
    val tonalElevation: Dp = Dp.Unspecified
)

val LocalBackgroundTheme = staticCompositionLocalOf { BackgroundTheme() }

// Authentic Microsoft Fluent 2 Light Color Scheme mapped to M3 roles
val LightDefaultColorScheme = lightColorScheme(
    primary = FluentBrand80,
    onPrimary = PureWhite,
    primaryContainer = FluentBrand160,
    onPrimaryContainer = FluentBrand70,
    secondary = FluentTealPrimary,
    onSecondary = PureWhite,
    secondaryContainer = FluentTealTint,
    onSecondaryContainer = FluentTealDark,
    tertiary = FluentGrapePrimary,
    onTertiary = PureWhite,
    tertiaryContainer = FluentGrapeTint,
    onTertiaryContainer = FluentGrapeDark,
    error = FluentRedPrimary,
    onError = PureWhite,
    errorContainer = FluentRedTint,
    onErrorContainer = FluentRedDark,
    background = FluentNeutralBg3,
    onBackground = FluentNeutralFg1,
    surface = FluentNeutralBg1,
    onSurface = FluentNeutralFg1,
    surfaceVariant = FluentNeutralBg4,
    onSurfaceVariant = FluentNeutralFg3,
    surfaceContainerLowest = FluentNeutralBg1,
    surfaceContainerLow = FluentNeutralBg2,
    surfaceContainer = FluentNeutralBg3,
    surfaceContainerHigh = FluentNeutralBg4,
    surfaceContainerHighest = FluentNeutralBg5,
    outline = FluentStroke1,
    outlineVariant = FluentStroke2,
    inverseSurface = Color(0xFF292929),
    inverseOnSurface = PureWhite,
    inversePrimary = FluentBrand100,
    surfaceTint = FluentBrand80
)

val FluentDefaultGradientColors = GradientColors(
    top = Color(0xFFE7F0FC),
    bottom = Win11BloomLavender,
    container = Win11MicaBase
)

val FluentDefaultBackgroundTheme = BackgroundTheme(
    color = Win11MicaBase,
    tonalElevation = 0.dp
)

// Windows 11 (WinUI 3) Control & Overlay Corner Radii: tight 4.dp controls, 8.dp cards/dialogs
val KasirShapes = Shapes(
    extraSmall = RoundedCornerShape(2.dp),
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(4.dp),
    large = RoundedCornerShape(8.dp),
    extraLarge = RoundedCornerShape(12.dp)
)

@Composable
fun KasirCoreTheme(
    content: @Composable () -> Unit
) {
    FluentTheme(
        themeMode = ThemeMode.Light
    ) {
        CompositionLocalProvider(
            LocalGradientColors provides FluentDefaultGradientColors,
            LocalBackgroundTheme provides FluentDefaultBackgroundTheme
        ) {
            MaterialTheme(
                colorScheme = LightDefaultColorScheme,
                typography = KasirTypography,
                shapes = KasirShapes,
                content = content
            )
        }
    }
}
