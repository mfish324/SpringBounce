package com.example.springanimation

import androidx.compose.animation.core.Spring

/**
 * Data class representing physics configuration for the bouncing ball.
 *
 * @property gravityMultiplier Multiplier for accelerometer input (higher = stronger gravity effect)
 * @property dampingRatio Controls the bounciness of the spring animation
 * @property stiffness Controls how quickly the spring animation settles
 * @property ballSizeDp Size of the ball in density-independent pixels
 */
data class PhysicsSettings(
    val gravityMultiplier: Float = DEFAULT_GRAVITY_MULTIPLIER,
    val dampingRatio: Float = DEFAULT_DAMPING_RATIO,
    val stiffness: Float = DEFAULT_STIFFNESS,
    val ballSizeDp: Float = DEFAULT_BALL_SIZE_DP
) {
    companion object {
        // Default values
        const val DEFAULT_GRAVITY_MULTIPLIER = 2f
        const val DEFAULT_DAMPING_RATIO = Spring.DampingRatioMediumBouncy
        const val DEFAULT_STIFFNESS = Spring.StiffnessLow
        const val DEFAULT_BALL_SIZE_DP = 80f

        // Range constraints
        const val MIN_GRAVITY = 0.5f
        const val MAX_GRAVITY = 5f
        const val MIN_BALL_SIZE = 40f
        const val MAX_BALL_SIZE = 150f

        // Damping ratio presets
        const val DAMPING_HIGH_BOUNCE = Spring.DampingRatioHighBouncy
        const val DAMPING_MEDIUM_BOUNCE = Spring.DampingRatioMediumBouncy
        const val DAMPING_LOW_BOUNCE = Spring.DampingRatioLowBouncy
        const val DAMPING_NO_BOUNCE = Spring.DampingRatioNoBouncy

        // Stiffness presets
        const val STIFFNESS_VERY_LOW = Spring.StiffnessVeryLow
        const val STIFFNESS_LOW = Spring.StiffnessLow
        const val STIFFNESS_MEDIUM = Spring.StiffnessMedium
        const val STIFFNESS_HIGH = Spring.StiffnessHigh
    }

    /**
     * Validates and constrains physics settings to acceptable ranges.
     */
    fun validated(): PhysicsSettings = copy(
        gravityMultiplier = gravityMultiplier.coerceIn(MIN_GRAVITY, MAX_GRAVITY),
        dampingRatio = dampingRatio.coerceAtLeast(0f),
        stiffness = stiffness.coerceAtLeast(0f),
        ballSizeDp = ballSizeDp.coerceIn(MIN_BALL_SIZE, MAX_BALL_SIZE)
    )
}
