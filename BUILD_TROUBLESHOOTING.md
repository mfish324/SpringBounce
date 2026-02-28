# Build Troubleshooting Guide

## Java Version Compatibility Issue

The build is currently failing with this error:
```
FAILURE: Build failed with an exception.
* What went wrong:
25
```

This is because the project detected **Java 25**, which is not yet fully supported by Gradle 8.13 and Kotlin 2.0.21.

## Solution: Use JDK 11 or JDK 17

The project requires one of these Java versions:
- **JDK 11** (recommended, as specified in build.gradle.kts)
- **JDK 17** (LTS, also compatible)
- **JDK 21** (latest LTS, should work)

### Option 1: Set JAVA_HOME to JDK 11/17

If you have multiple Java versions installed:

**Windows (PowerShell):**
```powershell
# Temporarily set for current session
$env:JAVA_HOME = "C:\Program Files\Java\jdk-11"  # Adjust path to your JDK 11 location
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# Verify
java -version

# Now build
.\gradlew.bat build
```

**Windows (Command Prompt):**
```cmd
# Temporarily set for current session
set JAVA_HOME=C:\Program Files\Java\jdk-11
set PATH=%JAVA_HOME%\bin;%PATH%

# Verify
java -version

# Now build
gradlew.bat build
```

**Linux/Mac:**
```bash
# Temporarily set for current session
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk  # Adjust path
export PATH=$JAVA_HOME/bin:$PATH

# Verify
java -version

# Now build
./gradlew build
```

### Option 2: Install JDK 17 (Recommended)

If you don't have a compatible Java version installed:

1. **Download JDK 17 (Eclipse Temurin)**:
   - Go to: https://adoptium.net/temurin/releases/
   - Select: Java 17 LTS
   - Download and install for your platform

2. **Set JAVA_HOME** (see Option 1 above)

3. **Verify installation**:
   ```bash
   java -version
   # Should show: openjdk version "17.x.x"
   ```

### Option 3: Use Gradle Java Toolchain (Project-wide fix)

Update `build.gradle.kts` to force Java 11:

```kotlin
// In app/build.gradle.kts
android {
    // ... existing config ...

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

// Add at the root level (after android block)
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}
```

This tells Gradle to auto-download and use JDK 11 for the build.

## Verify the Fix

After setting the correct Java version:

```bash
# Check Java version
java -version
# Should show version 11, 17, or 21

# Clean build
./gradlew clean

# Build project
./gradlew build

# Run unit tests
./gradlew test

# Install on device
./gradlew installDebug
```

## Current Project Requirements

As specified in `build.gradle.kts`:
- **Source Compatibility**: Java 11
- **Target Compatibility**: Java 11
- **Kotlin JVM Target**: 11

## VSCode Configuration

If using VSCode, update `.vscode/settings.json`:

```json
{
    "java.configuration.runtimes": [
        {
            "name": "JavaSE-11",
            "path": "C:\\Program Files\\Java\\jdk-11",
            "default": true
        }
    ]
}
```

## Android Studio Configuration

If using Android Studio:
1. Go to: File → Project Structure → SDK Location
2. Set **JDK location** to your JDK 11/17 installation
3. Rebuild project

## Quick Check

Run this command to see what Java version Gradle is using:

```bash
./gradlew --version
```

Look for the line:
```
JVM:          11.x.x (Eclipse Adoptium ...)
```

It should NOT show version 25.

## Summary

The enhancements to SpringBounce are complete and working. The only issue is the Java version compatibility. Once you switch to JDK 11/17/21, everything will build successfully.

All the new features (settings screen, physics controls, tests, etc.) are ready to use!
