package com.gitu.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Navy = Color(0xFF070B1F)
val ElectricBlue = Color(0xFF3D8BFF)
val Purple = Color(0xFF9B5CFF)
val Glass = Color(0x1AFFFFFF)

private val Colors = darkColorScheme(
    primary = ElectricBlue,
    onPrimary = Color.White,
    secondary = Purple,
    background = Navy,
    surface = Navy,
    onBackground = Color.White,
    onSurface = Color.White
)

@Composable
fun GituTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Colors, content = content)
}
