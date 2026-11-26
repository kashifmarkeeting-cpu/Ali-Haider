package com.example.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.shape.RoundedCornerShape
import com.example.R
import com.example.data.SoloThemes
import com.example.model.SoloThemeConfig
import com.example.model.ThemeId
import com.example.model.ThemeMotif

val OutfitFontFamily = FontFamily(
    Font(R.font.outfit, FontWeight.Medium),
    Font(R.font.outfit, FontWeight.SemiBold),
    Font(R.font.outfit, FontWeight.Bold),
    Font(R.font.outfit, FontWeight.ExtraBold)
)

val PlusJakartaSansFontFamily = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val JetBrainsMonoFontFamily = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono, FontWeight.Medium)
)

val SoloTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 54.sp,
        lineHeight = 56.sp,
        letterSpacing = 1.5.sp
    ),
    displayMedium = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        lineHeight = 42.sp,
        letterSpacing = (-0.5).sp
    ),
    headlineLarge = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 34.sp,
        letterSpacing = (-0.25).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = OutfitFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),
    titleMedium = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 21.sp
    ),
    bodySmall = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),
    labelLarge = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 13.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = JetBrainsMonoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = PlusJakartaSansFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 1.6.sp
    )
)

val SoloShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Immutable
data class SoloAnimatedPalette(
    val id: ThemeId,
    val name: String,
    val subtitle: String,
    val motif: ThemeMotif,
    val bg: Color,
    val surface: Color,
    val surfaceElevated: Color,
    val accent: Color,
    val accentBright: Color,
    val accentMuted: Color,
    val border: Color,
    val borderSubtle: Color,
    val glow: Color,
    val text: Color,
    val textMuted: Color,
    val particleColors: List<Color>,
    val smokeColor: Color,
    val swatchStart: Color,
    val swatchEnd: Color
)

val LocalSoloPalette = staticCompositionLocalOf {
    val defaultTheme = SoloThemes.get(ThemeId.ROYAL_PURPLE)
    SoloAnimatedPalette(
        id = defaultTheme.id,
        name = defaultTheme.name,
        subtitle = defaultTheme.subtitle,
        motif = defaultTheme.motif,
        bg = defaultTheme.bg,
        surface = defaultTheme.surface,
        surfaceElevated = defaultTheme.surfaceElevated,
        accent = defaultTheme.accent,
        accentBright = defaultTheme.accentBright,
        accentMuted = defaultTheme.accentMuted,
        border = defaultTheme.border,
        borderSubtle = defaultTheme.borderSubtle,
        glow = defaultTheme.glow,
        text = defaultTheme.text,
        textMuted = defaultTheme.textMuted,
        particleColors = defaultTheme.particleColors,
        smokeColor = defaultTheme.smokeColor,
        swatchStart = defaultTheme.swatchStart,
        swatchEnd = defaultTheme.swatchEnd
    )
}

private val ThemeEase = CubicBezierEasing(0.16f, 1f, 0.3f, 1f)

@Composable
fun SoloAppTheme(
    themeConfig: SoloThemeConfig,
    content: @Composable () -> Unit
) {
    val animSpec = tween<Color>(durationMillis = 600, easing = ThemeEase)
    val bg by animateColorAsState(themeConfig.bg, animSpec, label = "bg")
    val surface by animateColorAsState(themeConfig.surface, animSpec, label = "surface")
    val surfaceElevated by animateColorAsState(themeConfig.surfaceElevated, animSpec, label = "surfaceElevated")
    val accent by animateColorAsState(themeConfig.accent, animSpec, label = "accent")
    val accentBright by animateColorAsState(themeConfig.accentBright, animSpec, label = "accentBright")
    val accentMuted by animateColorAsState(themeConfig.accentMuted, animSpec, label = "accentMuted")
    val border by animateColorAsState(themeConfig.border, animSpec, label = "border")
    val borderSubtle by animateColorAsState(themeConfig.borderSubtle, animSpec, label = "borderSubtle")
    val glow by animateColorAsState(themeConfig.glow, animSpec, label = "glow")
    val text by animateColorAsState(themeConfig.text, animSpec, label = "text")
    val textMuted by animateColorAsState(themeConfig.textMuted, animSpec, label = "textMuted")
    val smokeColor by animateColorAsState(themeConfig.smokeColor, animSpec, label = "smoke")

    val palette = SoloAnimatedPalette(
        id = themeConfig.id,
        name = themeConfig.name,
        subtitle = themeConfig.subtitle,
        motif = themeConfig.motif,
        bg = bg,
        surface = surface,
        surfaceElevated = surfaceElevated,
        accent = accent,
        accentBright = accentBright,
        accentMuted = accentMuted,
        border = border,
        borderSubtle = borderSubtle,
        glow = glow,
        text = text,
        textMuted = textMuted,
        particleColors = themeConfig.particleColors,
        smokeColor = smokeColor,
        swatchStart = themeConfig.swatchStart,
        swatchEnd = themeConfig.swatchEnd
    )

    val m3Scheme = darkColorScheme(
        primary = accentBright,
        onPrimary = Color.Black,
        primaryContainer = accentMuted,
        onPrimaryContainer = text,
        secondary = accent,
        onSecondary = Color.White,
        background = bg,
        onBackground = text,
        surface = surface,
        onSurface = text,
        surfaceVariant = surfaceElevated,
        onSurfaceVariant = textMuted,
        outline = border,
        outlineVariant = borderSubtle,
        error = Color(0xFFF43F5E),
        onError = Color.White
    )

    CompositionLocalProvider(LocalSoloPalette provides palette) {
        MaterialTheme(
            colorScheme = m3Scheme,
            typography = SoloTypography,
            shapes = SoloShapes,
            content = content
        )
    }
}
