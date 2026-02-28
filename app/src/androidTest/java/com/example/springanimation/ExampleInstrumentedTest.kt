package com.example.springanimation

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented UI tests for Compose components.
 * These tests run on an Android device or emulator.
 */
@RunWith(AndroidJUnit4::class)
class SpringBounceUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun springBounceScreen_displaysInstructions() {
        val settings = PhysicsSettings()

        composeTestRule.setContent {
            SpringBounceScreen(
                gravityX = { 0f },
                gravityY = { 0f },
                hasAccelerometer = true,
                settings = settings,
                onOpenSettings = {}
            )
        }

        // Verify instructions text is displayed
        composeTestRule
            .onNodeWithText("Tilt your device to move the ball!\nDrag to reposition it.")
            .assertIsDisplayed()
    }

    @Test
    fun springBounceScreen_showsWarningWhenNoAccelerometer() {
        val settings = PhysicsSettings()

        composeTestRule.setContent {
            SpringBounceScreen(
                gravityX = { 0f },
                gravityY = { 0f },
                hasAccelerometer = false,
                settings = settings,
                onOpenSettings = {}
            )
        }

        // Verify warning is displayed when no accelerometer
        composeTestRule
            .onNodeWithText("No Accelerometer Detected")
            .assertIsDisplayed()
    }

    @Test
    fun springBounceScreen_hidesWarningWithAccelerometer() {
        val settings = PhysicsSettings()

        composeTestRule.setContent {
            SpringBounceScreen(
                gravityX = { 0f },
                gravityY = { 0f },
                hasAccelerometer = true,
                settings = settings,
                onOpenSettings = {}
            )
        }

        // Verify warning is NOT displayed when accelerometer exists
        composeTestRule
            .onNodeWithText("No Accelerometer Detected")
            .assertDoesNotExist()
    }

    @Test
    fun springBounceScreen_hasSettingsButton() {
        val settings = PhysicsSettings()

        composeTestRule.setContent {
            SpringBounceScreen(
                gravityX = { 0f },
                gravityY = { 0f },
                hasAccelerometer = true,
                settings = settings,
                onOpenSettings = {}
            )
        }

        // Verify settings button is present
        composeTestRule
            .onNodeWithContentDescription("Settings")
            .assertIsDisplayed()
            .assertHasClickAction()
    }

    @Test
    fun settingsScreen_displaysAllControls() {
        val settings = PhysicsSettings()
        var settingsOpened = false

        composeTestRule.setContent {
            SettingsScreen(
                currentSettings = settings,
                onSettingsChanged = {},
                onNavigateBack = { settingsOpened = true }
            )
        }

        // Verify all setting labels are displayed
        composeTestRule.onNodeWithText("Gravity Multiplier").assertIsDisplayed()
        composeTestRule.onNodeWithText("Damping Ratio").assertIsDisplayed()
        composeTestRule.onNodeWithText("Stiffness").assertIsDisplayed()
        composeTestRule.onNodeWithText("Ball Size").assertIsDisplayed()

        // Verify reset button exists
        composeTestRule.onNodeWithText("Reset to Defaults").assertIsDisplayed()
    }

    @Test
    fun settingsScreen_backButtonNavigatesBack() {
        val settings = PhysicsSettings()
        var navigatedBack = false

        composeTestRule.setContent {
            SettingsScreen(
                currentSettings = settings,
                onSettingsChanged = {},
                onNavigateBack = { navigatedBack = true }
            )
        }

        // Click back button
        composeTestRule
            .onNodeWithContentDescription("Back")
            .performClick()

        // Verify navigation callback was triggered
        assert(navigatedBack)
    }

    @Test
    fun settingsScreen_resetButtonExists() {
        val settings = PhysicsSettings(gravityMultiplier = 4f)

        composeTestRule.setContent {
            SettingsScreen(
                currentSettings = settings,
                onSettingsChanged = {},
                onNavigateBack = {}
            )
        }

        // Verify reset button is clickable
        composeTestRule
            .onNodeWithText("Reset to Defaults")
            .assertIsDisplayed()
            .assertHasClickAction()
    }
}