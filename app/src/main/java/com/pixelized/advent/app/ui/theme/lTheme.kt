package com.pixelized.advent.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Stable
import androidx.compose.runtime.compositionLocalOf
import com.pixelized.advent.app.ui.theme.colors.colorScheme
import com.pixelized.advent.app.ui.theme.typography.typography


val LocalTheme = compositionLocalOf<AdventTheme> {
    error("Local Navigation no yet ready")
}

@Stable
data class AdventTheme(
    val colorScheme: ColorScheme,
    val typography: Typography,
)

@Composable
fun AdventOfCodeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val theme = AdventTheme(
        colorScheme = colorScheme(darkTheme = darkTheme),
        typography = typography(),
    )
    CompositionLocalProvider(
        LocalTheme provides theme,
    ) {
        MaterialTheme(
            colorScheme = theme.colorScheme,
            typography = theme.typography,
            content = content,
        )
    }
}

val MaterialTheme.advent: AdventTheme
    @Composable get() = LocalTheme.current
