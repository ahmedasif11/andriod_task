package com.example.firstapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val NorthColorScheme = lightColorScheme(
    primary = Ink,
    onPrimary = White,
    primaryContainer = Mist,
    onPrimaryContainer = Title,
    secondary = Muted,
    onSecondary = White,
    background = Stone,
    onBackground = Title,
    surface = White,
    onSurface = Title,
    surfaceVariant = Mist,
    onSurfaceVariant = Muted,
    outline = Line
)

@Composable
fun FirstApplicationTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NorthColorScheme,
        typography = Typography,
        content = content
    )
}
