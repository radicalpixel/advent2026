package com.pixelized.advent.app.ui.theme.typography

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.pixelized.advent.app.R

val SourceCodeProRegular = FontFamily(
    Font(R.font.source_code_pro_regular)
)

@Composable
fun typography(): Typography {
    val default = Typography()
    val material = default.copy(
        displayLarge = default.displayLarge.copy(fontFamily = SourceCodeProRegular),
        displayMedium = default.displayMedium.copy(fontFamily = SourceCodeProRegular),
        displaySmall = default.displaySmall.copy(fontFamily = SourceCodeProRegular),
        headlineLarge = default.headlineLarge.copy(fontFamily = SourceCodeProRegular),
        headlineMedium = default.headlineMedium.copy(fontFamily = SourceCodeProRegular),
        headlineSmall = default.headlineSmall.copy(fontFamily = SourceCodeProRegular),
        titleLarge = default.titleLarge.copy(fontFamily = SourceCodeProRegular),
        titleMedium = default.titleMedium.copy(fontFamily = SourceCodeProRegular),
        titleSmall = default.titleSmall.copy(fontFamily = SourceCodeProRegular),
        bodyLarge = default.bodyLarge.copy(fontFamily = SourceCodeProRegular),
        bodyMedium = default.bodyMedium.copy(fontFamily = SourceCodeProRegular),
        bodySmall = default.bodySmall.copy(fontFamily = SourceCodeProRegular),
        labelLarge = default.labelLarge.copy(fontFamily = SourceCodeProRegular),
        labelMedium = default.labelMedium.copy(fontFamily = SourceCodeProRegular),
        labelSmall = default.labelSmall.copy(fontFamily = SourceCodeProRegular),
    )
    return material
}