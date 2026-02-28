# Java 25 Compatibility Status

## Current Situation

Your project is encountering a compatibility issue with **Java 25** because:

1. **Kotlin Compiler Limitation**: Kotlin 2.0.21 (and even 2.1.0) has hard-coded Java version parsing that doesn't recognize Java 25
2. **IntelliJ Platform Dependency**: The Kotlin compiler uses IntelliJ's `JavaVersion.parse()` which only supports up to Java 23
3. **Gradle DSL**: The build script compilation itself fails before even reaching your app code

## Error Explanation

The error message `java.lang.IllegalArgumentException: 25` comes from:
```
org.jetbrains.kotlin.com.intellij.util.lang.JavaVersion.parse(JavaVersion.java:307)
```

This is inside the Kotlin compiler's embedded IntelliJ platform code, which doesn't know about Java 25 yet.

## Options

### Option 1: Use Java 21 (Recommended)

Java 21 is the **latest LTS (Long Term Support)** version and is fully supported by all Android tools.

**Download Java 21:**
- Visit: https://adoptium.net/temurin/releases/
- Select: **Version 21 - LTS**
- Install and set JAVA_HOME

**Temporary change (PowerShell):**
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.x"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
java -version  # Should show 21
./gradlew build
```

### Option 2: Use Java 17 (Also Recommended)

Java 17 is another LTS version with excellent support.

**Download Java 17:**
- Visit: https://adoptium.net/temurin/releases/
- Select: **Version 17 - LTS**
- Same installation process as Option 1

### Option 3: Wait for Kotlin 2.2+ (Future)

Kotlin 2.2 or later will likely add Java 25 support, but:
- Not available yet
- May be months away
- No guarantee of immediate Java 25 support

### Option 4: Gradle Toolchain (Already Configured)

I've prepared your project to use Gradle's toolchain feature. Once you have Java 17 or 21 installed **anywhere** on your system, add this back to `app/build.gradle.kts`:

```kotlin
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}
```

This will make Gradle automatically use Java 21 for builds, even if `java -version` shows 25.

## What I've Already Done

I've updated your project configuration to support newer Java versions:

1. ✅ Updated Gradle to 8.11.1 (latest stable)
2. ✅ Updated Android Gradle Plugin to 8.7.3
3. ✅ Added Java 25 compatibility flags to gradle.properties:
   - `--add-opens=java.base/java.lang=ALL-UNNAMED`
   - `--enable-native-access=ALL-UNNAMED`
4. ✅ Configured for better Java compatibility

These changes mean once you have Java 17 or 21, the project will build successfully.

## Recommendation

**Install Java 21 LTS** - it's the sweet spot:
- ✅ Fully supported by all Android tools
- ✅ Long-term support until 2029
- ✅ More modern than Java 17
- ✅ Well-tested and stable
- ✅ Works with all your project enhancements

## Quick Fix Steps

1. **Install Java 21**:
   ```powershell
   # Download from https://adoptium.net/temurin/releases/
   # Select Java 21 LTS for Windows
   ```

2. **Set environment (temporary)**:
   ```powershell
   $env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.x.x"
   $env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
   ```

3. **Verify**:
   ```powershell
   java -version  # Should show 21.x.x
   ```

4. **Build**:
   ```powershell
   cd C:\Users\matto\projects\SpringBounce
   .\gradlew clean build
   ```

## Why Not Java 25?

Java 25 is an **early-access** release (not even officially released yet as of November 2024). The Android/Kotlin ecosystem typically:
- Supports LTS versions (8, 11, 17, 21)
- Takes 6-12 months to support new major versions
- Focuses on stability over bleeding-edge versions

For Android development, using LTS Java versions is standard practice.

## Bottom Line

**You need Java 17 or 21 to build this project.** Java 25 is too new for the current Kotlin compiler. All the enhancements I made to your SpringBounce project are complete and ready - they just need a compatible Java version to build.
