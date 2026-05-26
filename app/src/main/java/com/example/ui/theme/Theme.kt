package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GoviDarkColorScheme = darkColorScheme(
    primary = VividEmerald,
    onPrimary = Color.White,
    secondary = SageGreen,
    onSecondary = Color.White,
    background = DeepForestDark,
    onBackground = Color.White,
    surface = CardDarkBg,
    onSurface = Color.White,
    surfaceVariant = CardDarkBgSecondary,
    onSurfaceVariant = Color.White
)

private val GoviLightColorScheme = lightColorScheme(
    primary = MossGreen,
    onPrimary = Color.White,
    secondary = SageGreen,
    onSecondary = Color.White,
    background = SurfaceLight,
    onBackground = TextBlack,
    surface = Color.White,
    onSurface = TextBlack,
    surfaceVariant = LightMint,
    onSurfaceVariant = TextBlack
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false, // We will manually switch or match design system
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) GoviDarkColorScheme else GoviLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
