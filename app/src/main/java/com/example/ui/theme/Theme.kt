package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DiguuLightColorScheme = lightColorScheme(
    primary = PrimaryBlue,
    onPrimary = OnPrimaryWhite,
    primaryContainer = PrimaryBlue.copy(alpha = 0.15f),
    onPrimaryContainer = LightTextPrimary,
    secondary = NeonPurple,
    onSecondary = OnPrimaryWhite,
    secondaryContainer = NeonPurple.copy(alpha = 0.15f),
    onSecondaryContainer = LightTextPrimary,
    tertiary = NeonCyan,
    onTertiary = OnPrimaryWhite,
    background = LightBackground,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = LightOutlineBorder,
    outlineVariant = LightOutlineBorder.copy(alpha = 0.5f),
    error = ErrorRed,
    errorContainer = ErrorRed.copy(alpha = 0.1f),
    onErrorContainer = ErrorRed
)

private val DiguuDarkColorScheme = darkColorScheme(
    primary = NeonBlue,
    onPrimary = OnPrimaryWhite,
    primaryContainer = PrimaryBlue.copy(alpha = 0.3f),
    onPrimaryContainer = TextPrimary,
    secondary = NeonPurple,
    onSecondary = OnPrimaryWhite,
    secondaryContainer = NeonPurple.copy(alpha = 0.25f),
    onSecondaryContainer = TextPrimary,
    tertiary = NeonCyan,
    onTertiary = OnPrimaryWhite,
    background = DarkBackground,
    onBackground = TextPrimary,
    surface = DarkSurface,
    onSurface = TextPrimary,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextSecondary,
    outline = OutlineBorder,
    outlineVariant = OutlineBorder.copy(alpha = 0.5f),
    error = ErrorRed,
    errorContainer = ErrorContainerRed,
    onErrorContainer = TextPrimary
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DiguuDarkColorScheme else DiguuLightColorScheme

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}

