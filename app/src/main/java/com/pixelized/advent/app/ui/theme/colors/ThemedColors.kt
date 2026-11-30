package com.pixelized.advent.app.ui.theme.colors


import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = AppolloColorPalette.BLUE_3,
    onPrimary = AppolloColorPalette.GREY_1,
    surface = AppolloColorPalette.BLACK_4,
    onSurface = AppolloColorPalette.GREY_1,
    error = AppolloColorPalette.RED_3,
    onError = AppolloColorPalette.GREY_1,
)

private val LightColorScheme = lightColorScheme(
    primary = AppolloColorPalette.BLUE_4,
    onPrimary = AppolloColorPalette.GREY_1,
    surface = AppolloColorPalette.GREY_2,
    onSurface = AppolloColorPalette.BLACK_6,
    error = AppolloColorPalette.RED_3,
    onError = AppolloColorPalette.GREY_1,
)

@Composable
fun colorScheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
): ColorScheme {
    return when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }
}