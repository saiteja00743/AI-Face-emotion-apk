package com.internship.robofaceemotion

import androidx.compose.ui.graphics.Color

enum class Emotion(
    val displayName: String,
    val eyeGlowIntensity: Float,
    val eyePulseSpeed: Float,
    val eyeTint: Color,
    val mouthAnimationSpeed: Float,
    val mouthBounceHeight: Float,
    val eyeRotationEnabled: Boolean,
    val eyesOpen: Boolean
) {
    HAPPY(
        displayName = "Happy",
        eyeGlowIntensity = 1.0f,
        eyePulseSpeed = 1.0f,
        eyeTint = Color.Cyan,
        mouthAnimationSpeed = 1.2f,
        mouthBounceHeight = 20f,
        eyeRotationEnabled = false,
        eyesOpen = true
    ),
    ANGRY(
        displayName = "Angry",
        eyeGlowIntensity = 1.2f,
        eyePulseSpeed = 2.0f,
        eyeTint = Color.Red,
        mouthAnimationSpeed = 1.8f,
        mouthBounceHeight = 10f,
        eyeRotationEnabled = false,
        eyesOpen = true
    ),
    SAD(
        displayName = "Sad",
        eyeGlowIntensity = 0.4f,
        eyePulseSpeed = 0.5f,
        eyeTint = Color(0xFF4080BF),
        mouthAnimationSpeed = 0.3f,
        mouthBounceHeight = 5f,
        eyeRotationEnabled = false,
        eyesOpen = true
    ),
    SLEEP(
        displayName = "Sleep",
        eyeGlowIntensity = 0.1f,
        eyePulseSpeed = 0.3f,
        eyeTint = Color(0xFF204060),
        mouthAnimationSpeed = 0f,
        mouthBounceHeight = 0f,
        eyeRotationEnabled = false,
        eyesOpen = false
    ),
    CURIOUS(
        displayName = "Curious",
        eyeGlowIntensity = 0.8f,
        eyePulseSpeed = 1.5f,
        eyeTint = Color(0xFF00E5FF),
        mouthAnimationSpeed = 0.8f,
        mouthBounceHeight = 12f,
        eyeRotationEnabled = true,
        eyesOpen = true
    )
}
