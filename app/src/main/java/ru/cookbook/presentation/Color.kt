package ru.cookbook.presentation

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val Tomato = Color(0xFFA9361E)
val Paper = Color(0xFFFFF9F1)
val Basil = Color(0xFF245C43)
val Cream = Color(0xFFF9EAD7)
val Palette = lightColorScheme(
    primary = Tomato, onPrimary = Color.White, background = Paper,
    surface = Paper, surfaceVariant = Cream, secondary = Basil,
    onSurface = Color(0xFF34231A), onBackground = Color(0xFF34231A),
    onSurfaceVariant = Color(0xFF604B3D)
)
