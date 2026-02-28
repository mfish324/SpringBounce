# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

Spring Bounce is an Android app that simulates a bouncing ball using spring physics and accelerometer input. Built with Kotlin and Jetpack Compose, targeting API 21–36.

## Build Commands

```bash
./gradlew build                  # Full build
./gradlew assembleDebug          # Debug APK only
./gradlew installDebug           # Build and install on connected device/emulator
./gradlew test                   # Run unit tests
./gradlew test --tests "com.example.springanimation.PreferencesManagerTest"  # Run a single test class
./gradlew connectedAndroidTest   # Run UI tests (requires device/emulator)
./gradlew clean                  # Clean build artifacts
```

## Build Toolchain

- **Gradle 8.13** with Kotlin DSL and version catalog (`gradle/libs.versions.toml`)
- **Java toolchain**: Configured to auto-download and use **Java 21 (Adoptium)** regardless of system JDK (see `app/build.gradle.kts`)
- JVM target: 11, source/target compatibility: Java 11
- `gradle.properties` includes `--add-opens` and `--enable-native-access` flags for Java 25 host compatibility

## Architecture

Single-activity app with manual navigation (no Navigation component). All source is in `app/src/main/java/com/example/springanimation/`.

- **MainActivity** — `ComponentActivity` + `SensorEventListener`. Owns the accelerometer lifecycle (register in `onResume`, unregister in `onPause`). Passes gravity values as lambda callbacks to composables.
- **MainNavigation** — Top-level composable managing screen state (`showSettings` boolean toggle between main screen and settings).
- **SpringBounceScreen** — Main UI. Runs a `LaunchedEffect` physics loop at ~60fps using `Animatable` with `spring()` animation specs. Supports touch drag via `pointerInput`/`detectDragGestures`.
- **SettingsScreen** — Compose UI with sliders for gravity multiplier, damping ratio, stiffness, and ball size. Uses a reusable `SettingSlider` composable.
- **PhysicsSettings** — Data class with validation (`validated()`). Holds all tunable physics constants with range constraints defined in its companion object.
- **PreferencesManager** — SharedPreferences wrapper for persisting `PhysicsSettings`.

## Key Patterns

- Physics parameters flow: `PhysicsSettings` → `PreferencesManager` (persistence) → `MainNavigation` (state holder) → `SpringBounceScreen` (consumer)
- Accelerometer values are stored as mutable fields in `MainActivity` and read via lambda closures in composables (not state objects — they update every 16ms)
- String resources are in `app/src/main/res/values/strings.xml`
- Theming: Material3 with dark color scheme (hardcoded background `0xFF1A1A2E`, accent `0xFF16E0BD`)

## Testing

- **Unit tests** (`app/src/test/`): JUnit 4 + Mockito. `PreferencesManagerTest` tests settings persistence.
- **UI tests** (`app/src/androidTest/`): Compose UI test framework with JUnit4 runner.
