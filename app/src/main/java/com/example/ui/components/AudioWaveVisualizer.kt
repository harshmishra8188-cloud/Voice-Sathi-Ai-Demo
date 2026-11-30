package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import com.example.ui.theme.MicGlowOrange
import com.example.ui.theme.SaffronSecondary
import kotlin.math.sin

@Composable
fun AudioWaveVisualizer(
    isListening: Boolean,
    isSpeaking: Boolean,
    rmsLevel: Float,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "wave_anim")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6.28f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    val primaryColor = MaterialTheme.colorScheme.primary
    val activeColor = if (isSpeaking) SaffronSecondary else MicGlowOrange

    Canvas(modifier = modifier.fillMaxWidth().height(48.dp)) {
        val width = size.width
        val height = size.height
        val centerY = height / 2f

        val barCount = 28
        val barSpacing = width / (barCount + 1)

        val baseAmplitude = when {
            isListening -> (rmsLevel * 2.5f).coerceIn(6f, 22f)
            isSpeaking -> 12f
            else -> 2f
        }

        for (i in 0 until barCount) {
            val x = (i + 1) * barSpacing
            val waveFactor = sin(phase + i * 0.35f)
            val barHeight = (baseAmplitude * (0.4f + 0.6f * waveFactor.coerceAtLeast(0.1f))).coerceAtLeast(3f)

            val color = if (isListening || isSpeaking) {
                if (i % 2 == 0) activeColor else primaryColor
            } else {
                Color.Gray.copy(alpha = 0.3f)
            }

            drawLine(
                color = color,
                start = Offset(x, centerY - barHeight),
                end = Offset(x, centerY + barHeight),
                strokeWidth = 4.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}
