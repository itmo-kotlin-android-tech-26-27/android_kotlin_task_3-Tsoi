package com.example.task_3.ui.theme

import androidx.annotation.DimenRes
import androidx.annotation.IntegerRes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.task_3.R

@Composable
internal fun appTypography(): Typography = Typography(
    displayLarge = appTextStyle(
        R.dimen.type_display_large_size, R.dimen.type_display_large_line_height, R.integer.type_weight_bold,
    ),
    displayMedium = appTextStyle(
        R.dimen.type_display_medium_size, R.dimen.type_display_medium_line_height, R.integer.type_weight_bold,
    ),
    headlineLarge = appTextStyle(
        R.dimen.type_headline_large_size, R.dimen.type_headline_large_line_height, R.integer.type_weight_bold,
    ),
    headlineMedium = appTextStyle(
        R.dimen.type_headline_medium_size, R.dimen.type_headline_medium_line_height, R.integer.type_weight_bold,
    ),
    titleLarge = appTextStyle(
        R.dimen.type_title_large_size, R.dimen.type_title_large_line_height, R.integer.type_weight_bold,
    ),
    titleMedium = appTextStyle(
        R.dimen.type_title_medium_size, R.dimen.type_title_medium_line_height, R.integer.type_weight_medium,
    ),
    bodyLarge = appTextStyle(
        R.dimen.type_body_large_size, R.dimen.type_body_large_line_height, R.integer.type_weight_normal,
    ),
    bodyMedium = appTextStyle(
        R.dimen.type_body_medium_size, R.dimen.type_body_medium_line_height, R.integer.type_weight_normal,
    ),
    bodySmall = appTextStyle(
        R.dimen.type_body_small_size, R.dimen.type_body_small_line_height, R.integer.type_weight_normal,
    ),
    labelLarge = appTextStyle(
        R.dimen.type_label_large_size, R.dimen.type_label_large_line_height, R.integer.type_weight_medium,
    ),
    labelSmall = appTextStyle(
        R.dimen.type_label_small_size, R.dimen.type_label_small_line_height, R.integer.type_weight_medium,
    ),
)

@Composable
private fun appTextStyle(
    @DimenRes fontSizeRes: Int,
    @DimenRes lineHeightRes: Int,
    @IntegerRes fontWeightRes: Int,
): TextStyle {
    val fontSize = dimensionResource(fontSizeRes)
    val lineHeight = dimensionResource(lineHeightRes)
    val fontWeight = integerResource(fontWeightRes)
    return with(LocalDensity.current) {
        TextStyle(
            fontFamily = FontFamily.SansSerif,
            fontWeight = FontWeight(fontWeight),
            fontSize = fontSize.toSp(),
            lineHeight = lineHeight.toSp(),
        )
    }
}
