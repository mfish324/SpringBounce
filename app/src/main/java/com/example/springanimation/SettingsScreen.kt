package com.example.springanimation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

/**
 * Settings screen allowing users to customize physics parameters.
 *
 * @param currentSettings The current physics settings
 * @param onSettingsChanged Callback when settings are modified
 * @param onNavigateBack Callback to navigate back to main screen
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentSettings: PhysicsSettings,
    onSettingsChanged: (PhysicsSettings) -> Unit,
    onNavigateBack: () -> Unit
) {
    var settings by remember { mutableStateOf(currentSettings) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.settings)) },
                navigationIcon = {
                    IconButton(onClick = {
                        onSettingsChanged(settings)
                        onNavigateBack()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A2E),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1A1A2E))
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Section Header
            Text(
                text = stringResource(R.string.physics_settings),
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White
            )

            // Gravity Multiplier Slider
            SettingSlider(
                label = stringResource(R.string.gravity_multiplier),
                value = settings.gravityMultiplier,
                onValueChange = { settings = settings.copy(gravityMultiplier = it) },
                valueRange = PhysicsSettings.MIN_GRAVITY..PhysicsSettings.MAX_GRAVITY,
                steps = 8,
                valueLabel = "%.1fx".format(settings.gravityMultiplier)
            )

            // Damping Ratio Slider
            SettingSlider(
                label = stringResource(R.string.damping_ratio),
                value = settings.dampingRatio,
                onValueChange = { settings = settings.copy(dampingRatio = it) },
                valueRange = 0.3f..1.0f,
                steps = 6,
                valueLabel = getDampingLabel(settings.dampingRatio)
            )

            // Stiffness Slider
            SettingSlider(
                label = stringResource(R.string.stiffness),
                value = settings.stiffness,
                onValueChange = { settings = settings.copy(stiffness = it) },
                valueRange = PhysicsSettings.STIFFNESS_VERY_LOW..PhysicsSettings.STIFFNESS_HIGH,
                steps = 2,
                valueLabel = getStiffnessLabel(settings.stiffness)
            )

            // Ball Size Slider
            SettingSlider(
                label = stringResource(R.string.ball_size),
                value = settings.ballSizeDp,
                onValueChange = { settings = settings.copy(ballSizeDp = it) },
                valueRange = PhysicsSettings.MIN_BALL_SIZE..PhysicsSettings.MAX_BALL_SIZE,
                steps = 10,
                valueLabel = "${settings.ballSizeDp.toInt()}dp"
            )

            Spacer(modifier = Modifier.weight(1f))

            // Reset Button
            Button(
                onClick = {
                    settings = PhysicsSettings()
                    onSettingsChanged(settings)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF16E0BD)
                )
            ) {
                Text(
                    text = stringResource(R.string.reset_defaults),
                    color = Color.Black
                )
            }
        }
    }
}

/**
 * Reusable slider component for settings.
 */
@Composable
private fun SettingSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int,
    valueLabel: String
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White
            )
            Text(
                text = valueLabel,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF16E0BD)
            )
        }

        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            steps = steps,
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFF16E0BD),
                activeTrackColor = Color(0xFF16E0BD),
                inactiveTrackColor = Color(0xFF3A3A4E)
            )
        )
    }
}

/**
 * Gets a human-readable label for damping ratio value.
 */
@Composable
private fun getDampingLabel(damping: Float): String {
    return when {
        damping >= 0.9f -> stringResource(R.string.damping_no_bounce)
        damping >= 0.7f -> stringResource(R.string.damping_low_bounce)
        damping >= 0.5f -> stringResource(R.string.damping_medium_bounce)
        else -> stringResource(R.string.damping_high_bounce)
    }
}

/**
 * Gets a human-readable label for stiffness value.
 */
@Composable
private fun getStiffnessLabel(stiffness: Float): String {
    return when {
        stiffness >= PhysicsSettings.STIFFNESS_HIGH -> stringResource(R.string.stiffness_high)
        stiffness >= PhysicsSettings.STIFFNESS_MEDIUM -> stringResource(R.string.stiffness_medium)
        stiffness >= PhysicsSettings.STIFFNESS_LOW -> stringResource(R.string.stiffness_low)
        else -> stringResource(R.string.stiffness_very_low)
    }
}
