package ru.cookbook.presentation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun CookTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Palette,
        typography = CookType,
        shapes = CookShapes,
        content = content
    )
}
