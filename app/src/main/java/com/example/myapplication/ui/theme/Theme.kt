package com.example.myapplication.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Orange,
    secondary = LightOrange,
    background = White,
    surface = White,
    onPrimary = White,
    onSecondary = DarkOrange,
    onBackground = DarkOrange,
    onSurface = DarkOrange
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {k
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}