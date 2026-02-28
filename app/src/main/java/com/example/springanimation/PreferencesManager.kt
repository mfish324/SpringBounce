package com.example.springanimation

import android.content.Context
import android.content.SharedPreferences

/**
 * Manages persistent storage of physics settings using SharedPreferences.
 */
class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    companion object {
        private const val PREFS_NAME = "spring_bounce_prefs"
        private const val KEY_GRAVITY_MULTIPLIER = "gravity_multiplier"
        private const val KEY_DAMPING_RATIO = "damping_ratio"
        private const val KEY_STIFFNESS = "stiffness"
        private const val KEY_BALL_SIZE = "ball_size"
    }

    /**
     * Saves physics settings to SharedPreferences.
     */
    fun saveSettings(settings: PhysicsSettings) {
        prefs.edit().apply {
            putFloat(KEY_GRAVITY_MULTIPLIER, settings.gravityMultiplier)
            putFloat(KEY_DAMPING_RATIO, settings.dampingRatio)
            putFloat(KEY_STIFFNESS, settings.stiffness)
            putFloat(KEY_BALL_SIZE, settings.ballSizeDp)
            apply()
        }
    }

    /**
     * Loads physics settings from SharedPreferences.
     * Returns default settings if no saved settings exist.
     */
    fun loadSettings(): PhysicsSettings {
        return PhysicsSettings(
            gravityMultiplier = prefs.getFloat(
                KEY_GRAVITY_MULTIPLIER,
                PhysicsSettings.DEFAULT_GRAVITY_MULTIPLIER
            ),
            dampingRatio = prefs.getFloat(
                KEY_DAMPING_RATIO,
                PhysicsSettings.DEFAULT_DAMPING_RATIO
            ),
            stiffness = prefs.getFloat(
                KEY_STIFFNESS,
                PhysicsSettings.DEFAULT_STIFFNESS
            ),
            ballSizeDp = prefs.getFloat(
                KEY_BALL_SIZE,
                PhysicsSettings.DEFAULT_BALL_SIZE_DP
            )
        ).validated()
    }

    /**
     * Resets all settings to default values.
     */
    fun resetToDefaults() {
        saveSettings(PhysicsSettings())
    }
}
