package com.example.springanimation

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.example.springanimation.ui.theme.SpringBounceTheme
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Main activity for the Spring Bounce application.
 * Manages accelerometer sensor lifecycle and hosts the main UI.
 */
class MainActivity : ComponentActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null
    private lateinit var preferencesManager: PreferencesManager

    private var gravityX = 0f
    private var gravityY = 0f
    private var hasAccelerometer = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize preferences manager
        preferencesManager = PreferencesManager(this)

        // Initialize sensor system
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

        // Check if accelerometer is available
        hasAccelerometer = accelerometer != null

        // Show warning if no accelerometer is detected
        if (!hasAccelerometer) {
            Toast.makeText(
                this,
                getString(R.string.no_accelerometer_message),
                Toast.LENGTH_LONG
            ).show()
        }

        enableEdgeToEdge()
        setContent {
            SpringBounceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainNavigation(
                        gravityX = { gravityX },
                        gravityY = { gravityY },
                        hasAccelerometer = hasAccelerometer,
                        preferencesManager = preferencesManager
                    )
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Only register listener if accelerometer exists
        accelerometer?.also { accel ->
            sensorManager.registerListener(this, accel, SensorManager.SENSOR_DELAY_GAME)
        }
    }

    override fun onPause() {
        super.onPause()
        // Unregister sensor listener to save battery
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        event?.let {
            if (it.sensor.type == Sensor.TYPE_ACCELEROMETER) {
                // Load current settings to get gravity multiplier
                val settings = preferencesManager.loadSettings()

                // Get gravity values (X-axis inverted for natural motion)
                // Apply user-configurable gravity multiplier
                gravityX = -it.values[0] * settings.gravityMultiplier
                gravityY = it.values[1] * settings.gravityMultiplier
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Sensor accuracy changes are not used in this implementation
        // Could be extended to show warnings if accuracy is too low
    }
}

/**
 * Main navigation composable that handles screen switching.
 */
@Composable
fun MainNavigation(
    gravityX: () -> Float,
    gravityY: () -> Float,
    hasAccelerometer: Boolean,
    preferencesManager: PreferencesManager
) {
    var showSettings by remember { mutableStateOf(false) }
    var currentSettings by remember { mutableStateOf(preferencesManager.loadSettings()) }

    if (showSettings) {
        SettingsScreen(
            currentSettings = currentSettings,
            onSettingsChanged = { newSettings ->
                currentSettings = newSettings
                preferencesManager.saveSettings(newSettings)
            },
            onNavigateBack = { showSettings = false }
        )
    } else {
        SpringBounceScreen(
            gravityX = gravityX,
            gravityY = gravityY,
            hasAccelerometer = hasAccelerometer,
            settings = currentSettings,
            onOpenSettings = { showSettings = true }
        )
    }
}

/**
 * Main screen displaying the bouncing ball with physics simulation.
 *
 * @param gravityX Lambda providing current X-axis gravity value from accelerometer
 * @param gravityY Lambda providing current Y-axis gravity value from accelerometer
 * @param hasAccelerometer Whether device has an accelerometer sensor
 * @param settings Current physics settings
 * @param onOpenSettings Callback to open settings screen
 */
@Composable
fun SpringBounceScreen(
    gravityX: () -> Float,
    gravityY: () -> Float,
    hasAccelerometer: Boolean,
    settings: PhysicsSettings,
    onOpenSettings: () -> Unit
) {
    val configuration = LocalConfiguration.current
    val density = LocalDensity.current

    // Calculate screen dimensions in pixels
    val screenWidthPx = with(density) { configuration.screenWidthDp.dp.toPx() }
    val screenHeightPx = with(density) { configuration.screenHeightDp.dp.toPx() }

    // Use settings for ball size
    val ballSize = settings.ballSizeDp.dp
    val ballSizePx = with(density) { ballSize.toPx() }

    // Spring animations for position tracking
    val offsetX = remember { Animatable(screenWidthPx / 2 - ballSizePx / 2) }
    val offsetY = remember { Animatable(screenHeightPx / 2 - ballSizePx / 2) }

    val scope = rememberCoroutineScope()

    // Physics update loop - runs at ~60fps
    LaunchedEffect(settings) {
        while (true) {
            kotlinx.coroutines.delay(16) // ~60fps

            val gx = gravityX()
            val gy = gravityY()

            // Calculate new position with boundary constraints
            val newX = (offsetX.value + gx).coerceIn(0f, screenWidthPx - ballSizePx)
            val newY = (offsetY.value + gy).coerceIn(0f, screenHeightPx - ballSizePx)

            // Animate to new position using spring physics with user-configured parameters
            scope.launch {
                offsetX.animateTo(
                    targetValue = newX,
                    animationSpec = spring(
                        dampingRatio = settings.dampingRatio,
                        stiffness = settings.stiffness
                    )
                )
            }
            scope.launch {
                offsetY.animateTo(
                    targetValue = newY,
                    animationSpec = spring(
                        dampingRatio = settings.dampingRatio,
                        stiffness = settings.stiffness
                    )
                )
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1A2E))
    ) {
        // Instructions text
        Text(
            text = stringResource(R.string.instructions),
            color = Color.White,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 32.dp),
            style = MaterialTheme.typography.bodyLarge
        )

        // Warning for devices without accelerometer
        if (!hasAccelerometer) {
            Text(
                text = stringResource(R.string.no_accelerometer_title),
                color = Color(0xFFFF6B6B),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = 80.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }

        // Bouncing ball with drag gesture support
        Box(
            modifier = Modifier
                .size(ballSize)
                .offset {
                    IntOffset(
                        offsetX.value.roundToInt(),
                        offsetY.value.roundToInt()
                    )
                }
                .background(
                    color = Color(0xFF16E0BD),
                    shape = CircleShape
                )
                .pointerInput(Unit) {
                    detectDragGestures { change, dragAmount ->
                        change.consume()
                        scope.launch {
                            // Update position directly during drag (no spring animation)
                            val newX = (offsetX.value + dragAmount.x)
                                .coerceIn(0f, screenWidthPx - ballSizePx)
                            val newY = (offsetY.value + dragAmount.y)
                                .coerceIn(0f, screenHeightPx - ballSizePx)

                            offsetX.snapTo(newX)
                            offsetY.snapTo(newY)
                        }
                    }
                }
        )

        // Settings button (Floating Action Button)
        FloatingActionButton(
            onClick = onOpenSettings,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            containerColor = Color(0xFF16E0BD)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = stringResource(R.string.settings),
                tint = Color.Black
            )
        }
    }
}
