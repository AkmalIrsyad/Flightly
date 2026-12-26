package com.hexalomix.flightly.presentation.component

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.center
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Material 3 Expressive Loading Indicator (Wavy Scalloped Shape)
 * Ref: https://m3.material.io/components/loading-indicator/overview
 */
@Composable
fun LoadingIndicatorM3(
    modifier: Modifier = Modifier,
    size: Dp = 56.dp,
    contained: Boolean = true,
    color: Color = MaterialTheme.colorScheme.primary,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
    numLobes: Int = 10
) {
    val infiniteTransition = rememberInfiniteTransition(label = "m3_loading_transition")

    // Continuous Rotation
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    // Gentle Pulsing / Morphing Scale
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.86f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 850, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    val content = @Composable {
        Canvas(
            modifier = Modifier
                .size(if (contained) size * 0.62f else size)
                .graphicsLayer {
                    rotationZ = rotation
                    scaleX = scale
                    scaleY = scale
                }
        ) {
            val center = this.size.center
            val outerRadius = min(this.size.width, this.size.height) / 2f
            val amplitude = outerRadius * 0.12f
            val baseRadius = outerRadius - amplitude

            val path = Path()
            val steps = 140
            for (i in 0..steps) {
                val angle = (i.toFloat() / steps) * 2f * Math.PI.toFloat()
                val radius = baseRadius + amplitude * cos(numLobes * angle)
                val x = center.x + radius * cos(angle)
                val y = center.y + radius * sin(angle)

                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
            }
            path.close()
            drawPath(path = path, color = color)
        }
    }

    if (contained) {
        Surface(
            modifier = modifier.size(size),
            shape = CircleShape,
            color = containerColor
        ) {
            Box(contentAlignment = Alignment.Center) {
                content()
            }
        }
    } else {
        Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
            content()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoadingIndicatorM3Preview() {
    MaterialTheme {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Uncontained
            LoadingIndicatorM3(contained = false)
            Spacer(modifier = Modifier.width(24.dp))
            // Contained
            LoadingIndicatorM3(contained = true)
        }
    }
}
