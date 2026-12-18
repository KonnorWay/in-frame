package com.example.todolist.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.*
import androidx.compose.ui.unit.sp
import com.example.todolist.R

val Rubik = FontFamily(Font(R.font.rubik))
private fun style(size: Int, weight: FontWeight = FontWeight.Normal) =
    TextStyle(fontFamily = Rubik, fontSize = size.sp,
        lineHeight = (size + 5).sp, fontWeight = weight)

val FrameType = Typography(
    headlineLarge = style(32, FontWeight.Bold),
    headlineSmall = style(23, FontWeight.Bold),
    titleMedium = style(16, FontWeight.Medium),
    bodyLarge = style(16),
    bodyMedium = style(14),
    labelLarge = style(14, FontWeight.Medium),
    labelSmall = style(11, FontWeight.Bold)
)
