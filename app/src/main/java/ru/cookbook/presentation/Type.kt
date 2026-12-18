package ru.cookbook.presentation

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.sp
import ru.cookbook.R

private val manrope = FontFamily(Font(R.font.manrope))
val CookType = Typography(
    headlineLarge = TextStyle(fontFamily = manrope, fontSize = 30.sp, fontWeight = FontWeight.Bold),
    titleLarge = TextStyle(fontFamily = manrope, fontSize = 19.sp, fontWeight = FontWeight.Bold),
    bodyLarge = TextStyle(fontFamily = manrope, fontSize = 16.sp, lineHeight = 23.sp),
    bodyMedium = TextStyle(fontFamily = manrope, fontSize = 14.sp, lineHeight = 20.sp),
    labelLarge = TextStyle(fontFamily = manrope, fontSize = 14.sp, fontWeight = FontWeight.Bold)
)
