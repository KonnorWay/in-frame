package com.example.todolist.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun FrameTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FrameColors,
        typography = FrameType,
        shapes = FrameShapes,
        content = content
    )
}
