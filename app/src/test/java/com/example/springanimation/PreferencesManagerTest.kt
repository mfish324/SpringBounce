package com.example.springanimation

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.animation.core.Spring
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.*
import org.mockito.MockitoAnnotations

/**
 * Unit tests for PreferencesManager.
 * Tests persistence and retrieval of physics settings.
 *
 * Note: These tests require Mockito dependency for mocking Android components.
 * Add to build.gradle: testImplementation 'org.mockito:mockito-core:5.3.1'
 */
class PreferencesManagerTest {

    @Mock
    private lateinit var mockContext: Context

    @Mock
    private lateinit var mockSharedPreferences: SharedPreferences

    @Mock
    private lateinit var mockEditor: SharedPreferences.Editor

    private lateinit var preferencesManager: PreferencesManager

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)

        // Setup mock behavior
        `when`(mockContext.getSharedPreferences(anyString(), anyInt()))
            .thenReturn(mockSharedPreferences)
        `when`(mockSharedPreferences.edit()).thenReturn(mockEditor)
        `when`(mockEditor.putFloat(anyString(), anyFloat())).thenReturn(mockEditor)
        `when`(mockEditor.apply()).then { }

        preferencesManager = PreferencesManager(mockContext)
    }

    @Test
    fun loadSettings_returnsDefaultWhenNoSavedSettings() {
        // Mock no saved preferences
        `when`(mockSharedPreferences.getFloat(anyString(), anyFloat()))
            .thenAnswer { it.arguments[1] as Float }

        val settings = preferencesManager.loadSettings()

        assertEquals(PhysicsSettings.DEFAULT_GRAVITY_MULTIPLIER, settings.gravityMultiplier, 0.001f)
        assertEquals(PhysicsSettings.DEFAULT_DAMPING_RATIO, settings.dampingRatio, 0.001f)
        assertEquals(PhysicsSettings.DEFAULT_STIFFNESS, settings.stiffness, 0.001f)
        assertEquals(PhysicsSettings.DEFAULT_BALL_SIZE_DP, settings.ballSizeDp, 0.001f)
    }

    @Test
    fun saveSettings_callsEditorWithCorrectValues() {
        val settings = PhysicsSettings(
            gravityMultiplier = 3f,
            dampingRatio = 0.8f,
            stiffness = 300f,
            ballSizeDp = 100f
        )

        preferencesManager.saveSettings(settings)

        verify(mockEditor).putFloat(eq("gravity_multiplier"), eq(3f))
        verify(mockEditor).putFloat(eq("damping_ratio"), eq(0.8f))
        verify(mockEditor).putFloat(eq("stiffness"), eq(300f))
        verify(mockEditor).putFloat(eq("ball_size"), eq(100f))
        verify(mockEditor).apply()
    }

    @Test
    fun loadSettings_validatesReturnedSettings() {
        // Mock preferences returning invalid values
        `when`(mockSharedPreferences.getFloat(eq("gravity_multiplier"), anyFloat()))
            .thenReturn(10f) // Exceeds MAX_GRAVITY
        `when`(mockSharedPreferences.getFloat(eq("ball_size"), anyFloat()))
            .thenReturn(20f) // Below MIN_BALL_SIZE
        `when`(mockSharedPreferences.getFloat(eq("damping_ratio"), anyFloat()))
            .thenReturn(Spring.DampingRatioMediumBouncy)
        `when`(mockSharedPreferences.getFloat(eq("stiffness"), anyFloat()))
            .thenReturn(Spring.StiffnessLow)

        val settings = preferencesManager.loadSettings()

        // Should be constrained to valid ranges
        assertEquals(PhysicsSettings.MAX_GRAVITY, settings.gravityMultiplier, 0.001f)
        assertEquals(PhysicsSettings.MIN_BALL_SIZE, settings.ballSizeDp, 0.001f)
    }

    @Test
    fun resetToDefaults_savesDefaultSettings() {
        preferencesManager.resetToDefaults()

        verify(mockEditor).putFloat(eq("gravity_multiplier"), eq(PhysicsSettings.DEFAULT_GRAVITY_MULTIPLIER))
        verify(mockEditor).putFloat(eq("damping_ratio"), eq(PhysicsSettings.DEFAULT_DAMPING_RATIO))
        verify(mockEditor).putFloat(eq("stiffness"), eq(PhysicsSettings.DEFAULT_STIFFNESS))
        verify(mockEditor).putFloat(eq("ball_size"), eq(PhysicsSettings.DEFAULT_BALL_SIZE_DP))
        verify(mockEditor).apply()
    }
}
