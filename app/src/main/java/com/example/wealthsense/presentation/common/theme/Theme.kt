package com.example.wealthsense.presentation.common.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary            = Primary500,
    onPrimary          = Neutral900,
    primaryContainer   = Primary900,
    onPrimaryContainer = Primary300,

    secondary            = Secondary500,
    onSecondary          = Neutral800,
    secondaryContainer   = Neutral700,
    onSecondaryContainer = Secondary300,

    tertiary            = Tertiary500,
    onTertiary          = Neutral900,
    tertiaryContainer   = Tertiary900,
    onTertiaryContainer = Tertiary100,

    background       = Neutral800,      // #0F1B2D
    onBackground     = Secondary500,    // #F5F7FA

    surface          = Neutral700,
    onSurface        = Secondary500,
    surfaceVariant   = Neutral600,
    onSurfaceVariant = Neutral200,

    error            = Tertiary500,     // #FF5C5C
    onError          = Secondary500,

    outline          = Neutral500,
    outlineVariant   = Neutral600,
)

private val LightColorScheme = lightColorScheme(
    primary            = Primary500,
    onPrimary          = Secondary500,
    primaryContainer   = Primary100,
    onPrimaryContainer = Primary900,

    secondary            = Neutral700,
    onSecondary          = Secondary500,
    secondaryContainer   = Secondary400,
    onSecondaryContainer = Neutral800,

    tertiary            = Tertiary500,
    onTertiary          = Secondary500,
    tertiaryContainer   = Tertiary100,
    onTertiaryContainer = Tertiary900,

    background       = Secondary500,    // #F5F7FA
    onBackground     = Neutral800,      // #0F1B2D

    surface          = Secondary500,
    onSurface        = Neutral800,
    surfaceVariant   = Secondary400,
    onSurfaceVariant = Neutral400,

    error            = Tertiary500,
    onError          = Secondary500,

    outline          = Secondary300,
    outlineVariant   = Secondary400,
)

@Composable
fun WealthSenseTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor     = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars     = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = AppTypography,
        shapes      = AppShapes,
        content     = content
    )
}