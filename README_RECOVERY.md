# SpringBounce - Recovered and Configured for VSCode

## Recovery Status

**RECOVERED**: The MainActivity.kt file was corrupted (contained XML manifest content instead of Kotlin code).
The file has been reconstructed based on project context clues:
- Project name: SpringBounce/SpringAnimation
- Corrupted manifest indicated accelerometer feature requirement
- Jetpack Compose modern Android architecture

## Project Overview

**SpringBounce** is an interactive Android app demonstrating spring physics animations with accelerometer input.

### Features
- **Accelerometer Control**: Tilt your device to move a bouncing ball
- **Spring Physics**: Smooth, natural motion using Jetpack Compose spring animations
- **Touch Interaction**: Drag the ball to reposition it
- **Responsive Bouncing**: Medium bouncy damping with low stiffness for realistic motion

### Technologies
- Kotlin
- Jetpack Compose
- Material Design 3
- Android Sensor API (Accelerometer)
- Spring Physics Animations
- Android SDK 36 (minSdk: 21)

## Reconstructed Code

The MainActivity (`app/src/main/java/com/example/springanimation/MainActivity.kt:1`) now includes:
- SensorEventListener implementation for accelerometer data
- Composable UI with spring-animated ball
- Touch gesture detection for drag-and-drop
- Real-time gravity-based motion simulation

## Prerequisites

1. **Java Development Kit (JDK) 11 or higher**
   - Check: `java -version`
   - Download from: https://adoptium.net/

2. **Android SDK**
   - Install via Android Studio or command-line tools
   - Set `ANDROID_HOME` environment variable

3. **VSCode Extensions** (recommended)
   - Kotlin Language
   - Kotlin by fwcd
   - Java Extension Pack
   - Gradle for Java

## Setup Instructions

1. **Open in VSCode**
   ```bash
   code /mnt/c/Users/matto/projects/SpringBounce
   ```

2. **Install Recommended Extensions**
   - VSCode will prompt to install recommended extensions

3. **Sync Gradle**
   - The project should auto-sync when opened
   - Or run: `./gradlew build`

## Building the Project

### Using VSCode Tasks (Ctrl+Shift+B)

- **Build Debug** - Default build task
- **Build Release** - Create release APK
- **Clean** - Clean build artifacts
- **Install Debug APK** - Build and install to connected device
- **Run Tests** - Execute unit tests

### Using Terminal

```bash
# Build debug APK
./gradlew assembleDebug

# Install to device
./gradlew installDebug

# Run tests
./gradlew test

# Clean
./gradlew clean
```

## Running on Device/Emulator

1. **Connect Device or Start Emulator**
   ```bash
   # List devices
   adb devices
   ```

2. **Build and Install**
   ```bash
   ./gradlew installDebug
   ```

3. **Launch App**
   - From device: Tap the app icon
   - Or via adb: `adb shell am start -n com.example.springanimation/.MainActivity`

## How It Works

### Spring Animation
The app uses Jetpack Compose's `Animatable` with spring physics:
```kotlin
spring(
    dampingRatio = Spring.DampingRatioMediumBouncy,
    stiffness = Spring.StiffnessLow
)
```

### Accelerometer Integration
- Reads device tilt at ~60fps
- Converts accelerometer values to gravity forces
- Applies forces to ball position with spring animation
- Constrains ball within screen bounds

### User Interaction
- **Tilt Device**: Ball responds to gravity
- **Drag Ball**: Touch and drag to reposition
- Smooth spring transitions for all movements

## Project Structure

```
SpringBounce/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/springanimation/
│   │   │   │   ├── MainActivity.kt          # Main activity (RECOVERED)
│   │   │   │   └── ui/theme/                # Compose theme files
│   │   │   ├── res/                         # Resources
│   │   │   └── AndroidManifest.xml          # Updated with accelerometer permission
│   │   ├── androidTest/                     # Instrumented tests
│   │   └── test/                            # Unit tests
│   └── build.gradle.kts                     # App-level build config
└── .vscode/                                 # VSCode configuration
    ├── settings.json
    ├── tasks.json
    ├── launch.json
    └── extensions.json
```

## Key Implementation Details

### MainActivity.kt (`MainActivity.kt:38`)
- Implements `SensorEventListener`
- Manages accelerometer lifecycle (register/unregister)
- Provides gravity values to Compose UI

### SpringBounceScreen Composable (`MainActivity.kt:96`)
- Calculates screen dimensions
- Manages ball position with `Animatable`
- Updates position based on accelerometer input
- Handles touch gestures for repositioning

## Permissions

- `android.hardware.sensor.accelerometer` - Required for device tilt detection

## Testing

The app requires a physical device or emulator with accelerometer support to test the tilt functionality.

## Troubleshooting

### Accelerometer Not Working
- Ensure you're running on a physical device or emulator with sensor support
- Check that accelerometer permission is granted in manifest
- Try restarting the app

### Gradle Build Fails
- Ensure `ANDROID_HOME` is set correctly
- Check Java version: `java -version`
- Try: `./gradlew clean build`

## Notes

- Original MainActivity.kt was corrupted with XML content
- Reconstructed based on project intent and Android best practices
- Implements modern Jetpack Compose architecture
- Uses Material Design 3 theming

Happy coding!
