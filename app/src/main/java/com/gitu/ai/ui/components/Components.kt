package com.gitu.ai.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.gitu.ai.ui.theme.ElectricBlue
import com.gitu.ai.ui.theme.Glass
import com.gitu.ai.ui.theme.Purple

@Composable
fun AiOrb(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "orb")
    val pulse by transition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1600), RepeatMode.Reverse),
        label = "pulse"
    )
    Canvas(modifier.size(180.dp)) {
        val r = size.minDimension / 2 * pulse
        drawCircle(Brush.radialGradient(listOf(Purple.copy(alpha = 0.6f), Color.Transparent), radius = r), r)
        drawCircle(Brush.linearGradient(listOf(ElectricBlue, Purple)), r * 0.55f)
    }
}

@Composable
fun GlassCard(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        color = Glass,
        contentColor = Color.White,
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Glass)
    ) {
        Box(Modifier.padding(20.dp), contentAlignment = Alignment.Center) { Text(text) }
    }
}
