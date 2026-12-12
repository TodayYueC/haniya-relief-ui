package com.example.relief.theme

import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.material3.LocalTextStyle

val LocalReliefColors = staticCompositionLocalOf { ReliefPalettes.Platinum }
val LocalReliefType = staticCompositionLocalOf { ReliefType() }
private val miSansTypography = androidx.compose.material3.Typography().run {
    androidx.compose.material3.Typography(
        displayLarge = displayLarge.copy(fontFamily = MiSansFamily),
        displayMedium = displayMedium.copy(fontFamily = MiSansFamily),
        displaySmall = displaySmall.copy(fontFamily = MiSansFamily),
        headlineLarge = headlineLarge.copy(fontFamily = MiSansFamily),
        headlineMedium = headlineMedium.copy(fontFamily = MiSansFamily),
        headlineSmall = headlineSmall.copy(fontFamily = MiSansFamily),
        titleLarge = titleLarge.copy(fontFamily = MiSansFamily),
        titleMedium = titleMedium.copy(fontFamily = MiSansFamily),
        titleSmall = titleSmall.copy(fontFamily = MiSansFamily),
        bodyLarge = bodyLarge.copy(fontFamily = MiSansFamily),
        bodyMedium = bodyMedium.copy(fontFamily = MiSansFamily),
        bodySmall = bodySmall.copy(fontFamily = MiSansFamily),
        labelLarge = labelLarge.copy(fontFamily = MiSansFamily),
        labelMedium = labelMedium.copy(fontFamily = MiSansFamily),
        labelSmall = labelSmall.copy(fontFamily = MiSansFamily),
    )
}

object ReliefTheme {
    val colors: ReliefColors @Composable get() = LocalReliefColors.current
    val type: ReliefType @Composable get() = LocalReliefType.current
}

/** Static materials: switching theme replaces a complete, balanced palette together. */
@Composable
fun ReliefTheme(
    theme: ReliefPalette = ReliefPalette.PLATINUM,
    reducedMotion: Boolean = rememberSystemReducedMotion(),
    dark: Boolean = androidx.compose.foundation.isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val t = ReliefPalettes.of(theme, dark)
    val colors = t
    val scheme = (if (t.isDark) darkColorScheme() else lightColorScheme()).copy(
        primary = colors.accent, onPrimary = colors.on,
        primaryContainer = colors.soft, onPrimaryContainer = colors.accent,
        secondary = colors.acc2, onSecondary = colors.on,
        secondaryContainer = colors.soft2, onSecondaryContainer = colors.acc2,
        background = colors.bg, onBackground = colors.ink,
        surface = colors.glass2, onSurface = colors.ink,
        surfaceVariant = colors.track, onSurfaceVariant = colors.ink2,
        surfaceTint = Color.Transparent,
        surfaceContainer = colors.glass, surfaceContainerLow = colors.bg,
        surfaceContainerLowest = colors.bg, surfaceContainerHigh = colors.glass2,
        surfaceContainerHighest = colors.track,
        outline = colors.line, outlineVariant = colors.line,
        error = colors.danger, onError = Color.White, scrim = colors.scrim,
    )
    val type = ReliefType()
    MaterialTheme(colorScheme = scheme, typography = miSansTypography) {
        CompositionLocalProvider(
            LocalReliefColors provides colors,
            LocalReliefType provides type,
            LocalReducedMotion provides reducedMotion,
            LocalContentColor provides colors.ink,
            LocalTextStyle provides type.body.merge(TextStyle(color = colors.ink)),
            LocalTextSelectionColors provides TextSelectionColors(colors.accent, colors.soft),
            content = content,
        )
    }
}
