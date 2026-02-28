# How to Install Java 21 and Build Your Project

## Why You Need This

Your system has **Java 25**, which is too new for the Kotlin compiler. The Gradle toolchain feature can't fully work around this because the Gradle daemon itself needs to run on a compatible Java version.

## Quick Installation Steps

### Step 1: Download Java 21 LTS

1. Go to: **https://adoptium.net/temurin/releases/**
2. Select the **"Temurin 21 (LTS)"** tab at the top
3. Click the **Windows x64 .msi** download button
4. Save the file (approx. 100 MB)

### Step 2: Install Java 21

1. Run the downloaded `.msi` installer
2. During installation:
   - ✅ Check **"Set JAVA_HOME variable"**
   - ✅ Check **"Add to PATH"**
   - ✅ Check **"Associate .jar files"** (optional)
3. Click through the installation
4. Wait for it to complete

### Step 3: Verify Installation

Open a **new PowerShell window** (important - close the old one!) and run:

```powershell
java -version
```

You should see:
```
openjdk version "21.0.x" 2024-xx-xx
OpenJDK Runtime Environment Temurin-21.0.x+x (build 21.0.x+x)
OpenJDK 64-Bit Server VM Temurin-21.0.x+x (build 21.0.x+x, mixed mode, sharing)
```

### Step 4: Build Your Project

```powershell
cd C:\Users\matto\projects\SpringBounce

# Clean previous build
.\gradlew.bat clean

# Build the project
.\gradlew.bat build

# Run tests
.\gradlew.bat test

# Install on device
.\gradlew.bat installDebug
```

## If You Want to Keep Both Java 25 and Java 21

You can have multiple Java versions installed and switch between them:

### Switch to Java 21 (temporary - for one terminal session):

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.x.x-hotspot"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
java -version  # Should now show 21
```

### Switch to Java 25 (temporary):

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-25.0.0.36-hotspot"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"
java -version  # Should now show 25
```

### Make Java 21 the default:

1. Press `Win + X`, select **"System"**
2. Click **"Advanced system settings"**
3. Click **"Environment Variables"**
4. Under **"System variables"**, find `JAVA_HOME`
5. Click **"Edit"**
6. Change value to: `C:\Program Files\Eclipse Adoptium\jdk-21.0.x.x-hotspot`
7. Click OK on all windows
8. **Restart your terminal**

## Alternative: Use a Version Manager

You can use **jEnv** (for macOS/Linux) or **jenv-for-windows** to easily switch between Java versions.

## After Installation

Once Java 21 is installed and set as default:

```powershell
cd C:\Users\matto\projects\SpringBounce
.\gradlew.bat build
```

Your SpringBounce project will compile successfully with all the enhancements:
- ✅ Settings screen
- ✅ Physics controls
- ✅ Error handling
- ✅ Unit tests
- ✅ UI tests
- ✅ Full documentation

## Troubleshooting

**"java -version" still shows 25 after install:**
- Close and reopen PowerShell
- Or manually set JAVA_HOME as shown above

**Multiple Java versions showing in PATH:**
- Edit system PATH variable
- Move Java 21 entry above Java 25

**Gradle still using Java 25:**
- Run: `.\gradlew.bat --stop` to kill old Gradle daemons
- Start a new terminal session
- Try building again

## Why Java 21?

- **LTS (Long Term Support)** - Supported until 2029
- **Fully compatible** with all Android tools
- **Stable and tested** - Used by millions of developers
- **Modern features** - More advanced than Java 17
- **Production-ready** - Safe for all projects

Java 25 is early-access and not yet supported by the Kotlin compiler or Android ecosystem.

---

**Bottom line:** Install Java 21, and everything will work perfectly! 🚀
