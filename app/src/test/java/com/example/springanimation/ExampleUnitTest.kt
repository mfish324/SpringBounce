package com.example.springanimation

import androidx.compose.animation.core.Spring
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for PhysicsSettings data class.
 * Tests validation, constraints, and default values.
 */
class PhysicsSettingsTest {

    @Test
    fun defaultSettings_haveCorrectValues() {
        val settings = PhysicsSettings()

        assertEquals(2f, settings.gravityMultiplier, 0.001f)
        assertEquals(Spring.DampingRatioMediumBouncy, settings.dampingRatio, 0.001f)
        assertEquals(Spring.StiffnessLow, settings.stiffness, 0.001f)
        assertEquals(80f, settings.ballSizeDp, 0.001f)
    }

    @Test
    fun validated_constrainsGravityToMinimum() {
        val settings = PhysicsSettings(gravityMultiplier = 0.1f)
        val validated = settings.validated()

        assertEquals(PhysicsSettings.MIN_GRAVITY, validated.gravityMultiplier, 0.001f)
    }

    @Test
    fun validated_constrainsGravityToMaximum() {
        val settings = PhysicsSettings(gravityMultiplier = 10f)
        val validated = settings.validated()

        assertEquals(PhysicsSettings.MAX_GRAVITY, validated.gravityMultiplier, 0.001f)
    }

    @Test
    fun validated_constrainsBallSizeToMinimum() {
        val settings = PhysicsSettings(ballSizeDp = 10f)
        val validated = settings.validated()

        assertEquals(PhysicsSettings.MIN_BALL_SIZE, validated.ballSizeDp, 0.001f)
    }

    @Test
    fun validated_constrainsBallSizeToMaximum() {
        val settings = PhysicsSettings(ballSizeDp = 500f)
        val validated = settings.validated()

        assertEquals(PhysicsSettings.MAX_BALL_SIZE, validated.ballSizeDp, 0.001f)
    }

    @Test
    fun validated_constrainsDampingRatioToNonNegative() {
        val settings = PhysicsSettings(dampingRatio = -0.5f)
        val validated = settings.validated()

        assertTrue(validated.dampingRatio >= 0f)
    }

    @Test
    fun validated_constrainsStiffnessToNonNegative() {
        val settings = PhysicsSettings(stiffness = -100f)
        val validated = settings.validated()

        assertTrue(validated.stiffness >= 0f)
    }

    @Test
    fun validated_preservesValidValues() {
        val settings = PhysicsSettings(
            gravityMultiplier = 3f,
            dampingRatio = 0.5f,
            stiffness = 200f,
            ballSizeDp = 100f
        )
        val validated = settings.validated()

        assertEquals(3f, validated.gravityMultiplier, 0.001f)
        assertEquals(0.5f, validated.dampingRatio, 0.001f)
        assertEquals(200f, validated.stiffness, 0.001f)
        assertEquals(100f, validated.ballSizeDp, 0.001f)
    }

    @Test
    fun copy_modifiesOnlySpecifiedValues() {
        val original = PhysicsSettings()
        val modified = original.copy(gravityMultiplier = 4f)

        assertEquals(4f, modified.gravityMultiplier, 0.001f)
        assertEquals(original.dampingRatio, modified.dampingRatio, 0.001f)
        assertEquals(original.stiffness, modified.stiffness, 0.001f)
        assertEquals(original.ballSizeDp, modified.ballSizeDp, 0.001f)
    }

    @Test
    fun constants_haveExpectedRanges() {
        assertTrue(PhysicsSettings.MIN_GRAVITY < PhysicsSettings.MAX_GRAVITY)
        assertTrue(PhysicsSettings.MIN_BALL_SIZE < PhysicsSettings.MAX_BALL_SIZE)
        assertTrue(PhysicsSettings.MIN_GRAVITY > 0f)
        assertTrue(PhysicsSettings.MIN_BALL_SIZE > 0f)
    }

    @Test
    fun dampingPresets_areDifferent() {
        val presets = setOf(
            PhysicsSettings.DAMPING_HIGH_BOUNCE,
            PhysicsSettings.DAMPING_MEDIUM_BOUNCE,
            PhysicsSettings.DAMPING_LOW_BOUNCE,
            PhysicsSettings.DAMPING_NO_BOUNCE
        )

        // All presets should be unique
        assertEquals(4, presets.size)
    }

    @Test
    fun stiffnessPresets_areDifferent() {
        val presets = setOf(
            PhysicsSettings.STIFFNESS_VERY_LOW,
            PhysicsSettings.STIFFNESS_LOW,
            PhysicsSettings.STIFFNESS_MEDIUM,
            PhysicsSettings.STIFFNESS_HIGH
        )

        // All presets should be unique
        assertEquals(4, presets.size)
    }
}