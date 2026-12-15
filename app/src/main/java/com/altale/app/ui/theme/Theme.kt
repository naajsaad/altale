package com.altale.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Material 3 stripped to a single monochrome scheme: every surface is #000000.
private val AltaleColorScheme = darkColorScheme(
    primary = TextPrimary,
    onPrimary = AmoledBlack,
    primaryContainer = AmoledBlack,
    onPrimaryContainer = TextPrimary,
    secondary = TextPrimary,
    onSecondary = AmoledBlack,
    secondaryContainer = AmoledBlack,
    onSecondaryContainer = TextPrimary,
    tertiary = TextPrimary,
    onTertiary = AmoledBlack,
    background = AmoledBlack,
    onBackground = TextPrimary,
    surface = AmoledBlack,
    onSurface = TextPrimary,
    surfaceVariant = AmoledBlack,
    onSurfaceVariant = TextMuted,
    surfaceTint = Color.Transparent,
    surfaceBright = AmoledBlack,
    surfaceDim = AmoledBlack,
    surfaceContainerLowest = AmoledBlack,
    surfaceContainerLow = AmoledBlack,
    surfaceContainer = AmoledBlack,
    surfaceContainerHigh = AmoledBlack,
    surfaceContainerHighest = AmoledBlack,
    outline = HairlineColor,
    outlineVariant = HairlineColor,
    error = DeltaNegative,
    onError = TextPrimary
)

@Composable
fun AltaleTheme(content: @Composable () -> Unit) {
    // Always dark, no dynamic color: the app is AMOLED black by design.
    MaterialTheme(
        colorScheme = AltaleColorScheme,
        typography = AltaleTypography,
        content = content
    )
}
