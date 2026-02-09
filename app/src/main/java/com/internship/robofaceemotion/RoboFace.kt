package com.internship.robofaceemotion

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.PI

@Composable
fun RoboFace(
    emotion: Emotion,
    modifier: Modifier = Modifier
) {
    // Infinite animations
    val infiniteTransition = rememberInfiniteTransition(label = "robo_animation")
    
    // Pulsing animation for eyes
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (emotion.eyePulseSpeed > 0f) {
                    (1000 / emotion.eyePulseSpeed).toInt().coerceAtLeast(100)
                } else {
                    3000
                },
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    
    // Rotation for curious emotion
    val eyeRotation by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "rotation"
    )
    
    // Mouth bar animations (5 bars)
    val barOffsets = (0..4).map { index ->
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = emotion.mouthBounceHeight,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = if (emotion.mouthAnimationSpeed > 0f) {
                        (800 / emotion.mouthAnimationSpeed).toInt().coerceAtLeast(100)
                    } else {
                        5000
                    },
                    delayMillis = index * 100,
                    easing = FastOutSlowInEasing
                ),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bar_$index"
        )
    }
    
    // Eye closing animation for sleep
    val eyeOpenness by animateFloatAsState(
        targetValue = if (emotion.eyesOpen) 1f else 0.2f,
        animationSpec = tween(1000),
        label = "eye_openness"
    )
    
    Canvas(modifier = modifier.fillMaxSize()) {
        val centerX = size.width / 2f
        val centerY = size.height / 2f
        
        // Eye parameters
        val eyeRadius = size.minDimension * 0.15f
        val eyeSpacing = size.width * 0.25f
        val leftEyeCenter = Offset(centerX - eyeSpacing, centerY - size.height * 0.1f)
        val rightEyeCenter = Offset(centerX + eyeSpacing, centerY - size.height * 0.1f)
        
        // Draw left eye
        drawRoboEye(
            center = leftEyeCenter,
            radius = eyeRadius,
            emotion = emotion,
            pulseAlpha = pulseAlpha,
            rotation = if (emotion.eyeRotationEnabled) eyeRotation else 0f,
            openness = eyeOpenness
        )
        
        // Draw right eye
        drawRoboEye(
            center = rightEyeCenter,
            radius = eyeRadius,
            emotion = emotion,
            pulseAlpha = pulseAlpha,
            rotation = if (emotion.eyeRotationEnabled) -eyeRotation else 0f,
            openness = eyeOpenness
        )
        
        // Draw nose
        drawNose(
            center = Offset(centerX, centerY + size.height * 0.05f),
            size = size.minDimension * 0.06f,
            emotion = emotion,
            pulseAlpha = pulseAlpha
        )
        
        // Draw mouth
        drawMouth(
            center = Offset(centerX, centerY + size.height * 0.2f),
            barOffsets = barOffsets.map { it.value },
            emotion = emotion,
            pulseAlpha = pulseAlpha
        )
    }
}

private fun DrawScope.drawRoboEye(
    center: Offset,
    radius: Float,
    emotion: Emotion,
    pulseAlpha: Float,
    rotation: Float,
    openness: Float
) {
    val actualRadius = radius * openness
    
    rotate(rotation, center) {
        // Outer cyan ring (identity layer)
        drawCircle(
            color = emotion.eyeTint.copy(alpha = 0.8f * emotion.eyeGlowIntensity * pulseAlpha),
            radius = actualRadius,
            center = center,
            style = Stroke(width = 8f)
        )
        
        // Outer glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    emotion.eyeTint.copy(alpha = 0.3f * emotion.eyeGlowIntensity * pulseAlpha),
                    Color.Transparent
                ),
                center = center,
                radius = actualRadius * 1.2f
            ),
            radius = actualRadius * 1.2f,
            center = center
        )
        
        // Middle blue ring (processing layer)
        drawCircle(
            color = Color(0xFF2196F3).copy(alpha = 0.6f * emotion.eyeGlowIntensity * pulseAlpha),
            radius = actualRadius * 0.7f,
            center = center,
            style = Stroke(width = 6f)
        )
        
        // Inner white core (energy source)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color.White.copy(alpha = emotion.eyeGlowIntensity * pulseAlpha),
                    Color(0xFFE0E0E0).copy(alpha = 0.8f * emotion.eyeGlowIntensity * pulseAlpha)
                ),
                center = center,
                radius = actualRadius * 0.35f
            ),
            radius = actualRadius * 0.35f,
            center = center
        )
        
        // Circuit-like radial lines
        val lineCount = 8
        for (i in 0 until lineCount) {
            val angle = (i * 360f / lineCount) * (PI / 180f).toFloat()
            val startRadius = actualRadius * 0.4f
            val endRadius = actualRadius * 0.65f
            
            drawLine(
                color = emotion.eyeTint.copy(alpha = 0.4f * emotion.eyeGlowIntensity * pulseAlpha),
                start = Offset(
                    center.x + cos(angle) * startRadius,
                    center.y + sin(angle) * startRadius
                ),
                end = Offset(
                    center.x + cos(angle) * endRadius,
                    center.y + sin(angle) * endRadius
                ),
                strokeWidth = 2f
            )
        }
        
        // Circuit dots
        val dotCount = 12
        for (i in 0 until dotCount) {
            val angle = (i * 360f / dotCount) * (PI / 180f).toFloat()
            val dotRadius = actualRadius * 0.55f
            
            drawCircle(
                color = emotion.eyeTint.copy(alpha = 0.6f * emotion.eyeGlowIntensity * pulseAlpha),
                radius = 3f,
                center = Offset(
                    center.x + cos(angle) * dotRadius,
                    center.y + sin(angle) * dotRadius
                )
            )
        }
    }
}

private fun DrawScope.drawNose(
    center: Offset,
    size: Float,
    emotion: Emotion,
    pulseAlpha: Float
) {
    // Inverted V / triangular outline
    val path = Path().apply {
        moveTo(center.x - size, center.y + size)
        lineTo(center.x, center.y - size * 0.5f)
        lineTo(center.x + size, center.y + size)
    }
    
    drawPath(
        path = path,
        color = Color.White.copy(alpha = 0.6f * emotion.eyeGlowIntensity * pulseAlpha),
        style = Stroke(width = 3f)
    )
    
    // Small glowing dot below center (sensor node)
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                emotion.eyeTint.copy(alpha = 0.8f * emotion.eyeGlowIntensity * pulseAlpha),
                Color.Transparent
            ),
            center = Offset(center.x, center.y + size * 1.5f),
            radius = size * 0.5f
        ),
        radius = size * 0.5f,
        center = Offset(center.x, center.y + size * 1.5f)
    )
    
    drawCircle(
        color = emotion.eyeTint.copy(alpha = emotion.eyeGlowIntensity * pulseAlpha),
        radius = size * 0.3f,
        center = Offset(center.x, center.y + size * 1.5f)
    )
}

private fun DrawScope.drawMouth(
    center: Offset,
    barOffsets: List<Float>,
    emotion: Emotion,
    pulseAlpha: Float
) {
    val barWidth = 30f
    val barSpacing = 15f
    val totalWidth = (barWidth * 5) + (barSpacing * 4)
    val startX = center.x - totalWidth / 2f
    
    barOffsets.forEachIndexed { index, offset ->
        val barX = startX + (index * (barWidth + barSpacing))
        val barHeight = 40f + offset
        val barY = center.y - barHeight / 2f
        
        // Glow effect
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    emotion.eyeTint.copy(alpha = 0.3f * emotion.eyeGlowIntensity * pulseAlpha),
                    Color.Transparent
                ),
                startY = barY - 10f,
                endY = barY + barHeight + 10f
            ),
            topLeft = Offset(barX - 5f, barY - 5f),
            size = androidx.compose.ui.geometry.Size(barWidth + 10f, barHeight + 10f)
        )
        
        // Bar itself
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    emotion.eyeTint.copy(alpha = emotion.eyeGlowIntensity * pulseAlpha),
                    emotion.eyeTint.copy(alpha = 0.6f * emotion.eyeGlowIntensity * pulseAlpha)
                )
            ),
            topLeft = Offset(barX, barY),
            size = androidx.compose.ui.geometry.Size(barWidth, barHeight)
        )
    }
}
