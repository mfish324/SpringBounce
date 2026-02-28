# Spring Bounce

An interactive Android application demonstrating spring physics animations combined with accelerometer sensor input. Built with Jetpack Compose and modern Android development practices.

## Features

### Core Functionality
- **Real-time Physics Simulation**: Smooth 60fps physics engine with spring-based animations
- **Accelerometer Integration**: Ball responds naturally to device tilting
- **Touch Interaction**: Drag the ball to reposition it manually
- **Customizable Physics**: Adjust gravity, damping, stiffness, and ball size

### Settings & Customization
- **Gravity Multiplier** (0.5x - 5.0x): Control how strongly the ball responds to device tilt
- **Damping Ratio**: Adjust bounciness from high bounce to no bounce
- **Stiffness**: Control animation speed (very low to high)
- **Ball Size** (40dp - 150dp): Customize the ball's visual size
- **Persistent Settings**: All customizations are saved automatically

### User Experience
- Error handling for devices without accelerometer
- Visual feedback and warnings
- Intuitive settings interface with real-time preview
- Material Design 3 theming with dynamic colors

## Technology Stack

- **Language**: Kotlin 2.0.21
- **UI Framework**: Jetpack Compose
- **Build System**: Gradle 8.13 with Kotlin DSL
- **Min SDK**: Android 5.0 (API 21)
- **Target SDK**: API 36

### Key Libraries
- Jetpack Compose (Material3)
- AndroidX Core KTX
- Lifecycle Runtime KTX
- Android Sensor Framework

## Project Structure

```
app/src/main/java/com/example/springanimation/
├── MainActivity.kt              # Main activity with sensor management
├── PhysicsSettings.kt           # Physics configuration data class
├── PreferencesManager.kt        # Settings persistence
├── SettingsScreen.kt            # Settings UI composable
└── ui/theme/                    # Material3 theme configuration
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

## Building the Project

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- JDK 11 or later
- Android SDK with API 36

### Build Instructions

1. Clone the repository:
```bash
git clone <repository-url>
cd SpringBounce
```

2. Open the project in Android Studio or VSCode

3. Build the project:
```bash
./gradlew build
```

4. Run on device/emulator:
```bash
./gradlew installDebug
```

### VSCode Development

This project includes VSCode configuration with tasks for:
- Building debug/release APKs
- Installing on connected devices
- Running tests
- Cleaning build artifacts

## Testing

### Unit Tests
Located in `app/src/test/`:
- **PhysicsSettingsTest**: Tests physics validation and constraints
- **PreferencesManagerTest**: Tests settings persistence (requires Mockito)

Run unit tests:
```bash
./gradlew test
```

### UI Tests
Located in `app/src/androidTest/`:
- **SpringBounceUITest**: Tests Compose UI components and interactions

Run UI tests (requires connected device/emulator):
```bash
./gradlew connectedAndroidTest
```

## Architecture

### Physics Engine
- **Update Rate**: 60fps (16ms frame time)
- **Animation System**: Jetpack Compose `Animatable` with spring physics
- **Boundary Detection**: Automatic screen edge constraints
- **State Management**: Reactive state with Compose remember/mutableStateOf

### Sensor Management
- Lifecycle-aware registration/unregistration
- Configurable sampling rate (SENSOR_DELAY_GAME)
- Graceful degradation when accelerometer unavailable
- Real-time gravity value processing with axis inversion

### Data Persistence
- SharedPreferences for settings storage
- Automatic validation of saved values
- Reset to defaults functionality

## Code Documentation

All classes and functions include comprehensive KDoc comments:
- **MainActivity.kt**: Sensor lifecycle and UI hosting
- **PhysicsSettings.kt**: Physics parameter configuration with validation
- **PreferencesManager.kt**: Settings persistence layer
- **SettingsScreen.kt**: Settings UI with interactive controls

## Physics Parameters

### Damping Ratio
Controls how bouncy the spring animation is:
- **High Bounce** (~0.3): Very bouncy with multiple oscillations
- **Medium Bounce** (~0.5): Balanced bounce
- **Low Bounce** (~0.7): Minimal bounce
- **No Bounce** (1.0): Critically damped, no overshoot

### Stiffness
Controls animation speed:
- **Very Low** (50): Slow, fluid motion
- **Low** (200): Default, smooth animation
- **Medium** (1500): Faster response
- **High** (10000): Very responsive, quick settling

### Gravity Multiplier
Scales accelerometer input:
- Lower values: Subtle, gentle movement
- Higher values: Dramatic, responsive movement

## Error Handling

- **No Accelerometer**: Shows warning toast and UI message, allows manual dragging
- **Invalid Settings**: Automatic validation and constraint to safe ranges
- **Sensor Errors**: Graceful handling with null safety

## Contributing

This is a demonstration/educational project. Potential enhancements:
- [ ] Multiple ball physics
- [ ] Collision detection between balls
- [ ] Different ball colors/themes
- [ ] Performance metrics overlay
- [ ] Additional sensor support (gyroscope)
- [ ] Export/import settings
- [ ] Animation recording/playback

## License

[Add your license here]

## Acknowledgments

Built using modern Android development best practices and the Jetpack Compose framework. Demonstrates sensor integration, physics simulation, and Material Design 3 theming.

## Version History

### Version 1.0
- Initial release with spring physics simulation
- Accelerometer integration
- Settings screen with customizable physics
- Comprehensive test coverage
- Full documentation

## Support

For issues, questions, or contributions, please [open an issue](link-to-issues) on the project repository.
