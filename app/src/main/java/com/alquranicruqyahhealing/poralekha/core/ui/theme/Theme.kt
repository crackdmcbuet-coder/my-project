package com.alquranicruqyahhealing.poralekha.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode

/** Brand colours that have no Material 3 role. Read through [PoralekhaTheme.brand]. */
@Immutable
data class BrandColors(
    val gradientStart: Color,
    val gradientEnd: Color,
    /** Text and icons on the gradient. */
    val onGradient: Color,
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color,
    val isDark: Boolean,
) {
    /** The green-to-teal header gradient of the site. */
    val gradient: Brush get() = Brush.linearGradient(listOf(gradientStart, gradientEnd))
}

private val LightBrand = BrandColors(
    gradientStart = Color(0xFF15803D),
    gradientEnd = Color(0xFF0E7490),
    onGradient = Color.White,
    success = Color(0xFF15803D),
    onSuccess = Color.White,
    warning = Color(0xFFB45309),
    onWarning = Color.White,
    isDark = false,
)

private val DarkBrand = BrandColors(
    gradientStart = Color(0xFF14532D),
    gradientEnd = Color(0xFF134E5E),
    onGradient = Color(0xFFF0FDF4),
    success = Color(0xFF4ADE80),
    onSuccess = Color(0xFF052E16),
    warning = Color(0xFFFBBF24),
    onWarning = Color(0xFF3B2300),
    isDark = true,
)

private val LightColors: ColorScheme = lightColorScheme(
    primary = Color(0xFF15803D),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCFCE7),
    onPrimaryContainer = Color(0xFF14532D),
    secondary = Color(0xFF0E7490),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFFAFE),
    onSecondaryContainer = Color(0xFF164E63),
    tertiary = Color(0xFFB45309),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFEF3C7),
    onTertiaryContainer = Color(0xFF78350F),
    error = Color(0xFFB91C1C),
    onError = Color.White,
    errorContainer = Color(0xFFFEE2E2),
    onErrorContainer = Color(0xFF7F1D1D),
    background = Color(0xFFF7FAF7),
    onBackground = Color(0xFF17201A),
    surface = Color(0xFFF7FAF7),
    onSurface = Color(0xFF17201A),
    surfaceVariant = Color(0xFFE1E9E2),
    onSurfaceVariant = Color(0xFF445048),
    surfaceTint = Color(0xFF15803D),
    outline = Color(0xFF74817A),
    outlineVariant = Color(0xFFCBD5CD),
    inverseSurface = Color(0xFF2B322D),
    inverseOnSurface = Color(0xFFEEF3EE),
    inversePrimary = Color(0xFF4ADE80),
    surfaceDim = Color(0xFFD9E0DA),
    surfaceBright = Color(0xFFF7FAF7),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFFFFFFF),
    surfaceContainer = Color(0xFFEFF4EF),
    surfaceContainerHigh = Color(0xFFE9EFE9),
    surfaceContainerHighest = Color(0xFFE3EAE4),
)

private val DarkColors: ColorScheme = darkColorScheme(
    primary = Color(0xFF4ADE80),
    onPrimary = Color(0xFF052E16),
    primaryContainer = Color(0xFF166534),
    onPrimaryContainer = Color(0xFFDCFCE7),
    secondary = Color(0xFF22D3EE),
    onSecondary = Color(0xFF083344),
    secondaryContainer = Color(0xFF155E75),
    onSecondaryContainer = Color(0xFFCFFAFE),
    tertiary = Color(0xFFFBBF24),
    onTertiary = Color(0xFF3B2300),
    tertiaryContainer = Color(0xFF78350F),
    onTertiaryContainer = Color(0xFFFEF3C7),
    error = Color(0xFFFCA5A5),
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFEE2E2),
    background = Color(0xFF141815),
    onBackground = Color(0xFFE4EBE5),
    surface = Color(0xFF141815),
    onSurface = Color(0xFFE4EBE5),
    surfaceVariant = Color(0xFF39433D),
    onSurfaceVariant = Color(0xFFB7C3BA),
    surfaceTint = Color(0xFF4ADE80),
    outline = Color(0xFF828F86),
    outlineVariant = Color(0xFF39433D),
    inverseSurface = Color(0xFFE4EBE5),
    inverseOnSurface = Color(0xFF2B322D),
    inversePrimary = Color(0xFF15803D),
    surfaceDim = Color(0xFF141815),
    surfaceBright = Color(0xFF39403B),
    surfaceContainerLowest = Color(0xFF0F1210),
    surfaceContainerLow = Color(0xFF1C2120),
    surfaceContainer = Color(0xFF202624),
    surfaceContainerHigh = Color(0xFF272E2B),
    surfaceContainerHighest = Color(0xFF303834),
)

private val LocalBrandColors = staticCompositionLocalOf { LightBrand }

/** Bengali glyphs are taller than Latin ones: give every style more line height. */
private fun bengaliTypography(): Typography {
    val base = Typography()
    fun TextStyle.roomy(): TextStyle =
        copy(lineHeight = (fontSize.value * 1.5f).sp, letterSpacing = 0.sp)
    return Typography(
        displayLarge = base.displayLarge.roomy(),
        displayMedium = base.displayMedium.roomy(),
        displaySmall = base.displaySmall.roomy(),
        headlineLarge = base.headlineLarge.roomy(),
        headlineMedium = base.headlineMedium.roomy(),
        headlineSmall = base.headlineSmall.roomy(),
        titleLarge = base.titleLarge.roomy(),
        titleMedium = base.titleMedium.roomy(),
        titleSmall = base.titleSmall.roomy(),
        bodyLarge = base.bodyLarge.roomy(),
        bodyMedium = base.bodyMedium.roomy(),
        bodySmall = base.bodySmall.roomy(),
        labelLarge = base.labelLarge.roomy(),
        labelMedium = base.labelMedium.copy(fontSize = 12.sp).roomy(),
        labelSmall = base.labelSmall.copy(fontSize = 11.sp).roomy(),
    )
}

private val AppTypography = bengaliTypography()

/** Resolves a [ThemeMode] against the system setting. */
@Composable
@ReadOnlyComposable
fun ThemeMode.isDark(): Boolean = when (this) {
    ThemeMode.AUTO -> isSystemInDarkTheme()
    ThemeMode.LIGHT -> false
    ThemeMode.DARK -> true
}

/** The app theme: brand Material 3 colours (light and dark) and Bengali-friendly typography. */
@Composable
fun PoralekhaTheme(themeMode: ThemeMode = ThemeMode.AUTO, content: @Composable () -> Unit) {
    val dark = themeMode.isDark()
    CompositionLocalProvider(LocalBrandColors provides if (dark) DarkBrand else LightBrand) {
        MaterialTheme(
            colorScheme = if (dark) DarkColors else LightColors,
            typography = AppTypography,
            content = content,
        )
    }
}

object PoralekhaTheme {
    val brand: BrandColors
        @Composable @ReadOnlyComposable get() = LocalBrandColors.current
}
