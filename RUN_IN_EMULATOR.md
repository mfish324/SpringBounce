# Running SpringBounce in Android Emulator

## Why Use the Emulator?

- ✅ **100% Safe** - Virtual device, can't damage anything
- ✅ **No phone needed** - Runs on your computer
- ✅ **Easy to reset** - Just delete and recreate
- ✅ **Test features** - See the UI and test drag gestures
- ⚠️ **No accelerometer** - Can't test tilt feature (will show warning)

## Setup Android Emulator

### Option A: Using Android Studio (Recommended)

1. **Download Android Studio**:
   - Visit: https://developer.android.com/studio
   - Download and install

2. **Open your project**:
   - Launch Android Studio
   - Click "Open" → Navigate to `C:\Users\matto\projects\SpringBounce`

3. **Create a Virtual Device**:
   - Click "Device Manager" (phone icon in top toolbar)
   - Click "Create Device"
   - Select "Pixel 6" or any phone
   - Select "API 34" (or latest)
   - Click "Finish"

4. **Run the app**:
   - Click the green "Play" button in toolbar
   - Select your emulator
   - App will install and launch automatically

### Option B: Command Line (Faster)

If you have Android SDK installed:

```powershell
# Set Java 21
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot"
$env:PATH = "$env:JAVA_HOME\bin;$env:PATH"

# List available emulators
cd C:\Users\matto\AppData\Local\Android\Sdk\emulator
.\emulator.exe -list-avds

# Start an emulator (replace 'Pixel_6_API_34' with your AVD name)
.\emulator.exe -avd Pixel_6_API_34 &

# Wait for emulator to boot (1-2 minutes)
# Then install the app:
cd C:\Users\matto\projects\SpringBounce
.\gradlew.bat installDebug
```

## What You'll See in the Emulator

1. **First launch**:
   - Toast message: "This device doesn't have an accelerometer sensor..."
   - Red warning text: "No Accelerometer Detected"
   - Ball in center of screen

2. **You can test**:
   - ✅ Drag the ball around with your mouse
   - ✅ Click the settings button (bottom-right)
   - ✅ Adjust physics sliders
   - ✅ See UI animations
   - ✅ Test reset button

3. **You can't test**:
   - ❌ Tilt/gravity feature (no physical accelerometer)
   - But you can see it handles the missing sensor gracefully!

## Emulator Controls

- **Mouse** = Touch input
- **Click and drag** = Swipe/drag
- **Scroll wheel** = Pinch to zoom (in some apps)
- **Rotate** = Use emulator toolbar buttons

## Benefits for Your Project

The emulator proves:
- ✅ App installs correctly
- ✅ UI renders properly
- ✅ Error handling works (missing accelerometer)
- ✅ Settings screen functions
- ✅ Touch gestures work
- ✅ No crashes

## Quick Start Video Guide

If you want visual guidance:
1. Search YouTube for "Android Studio emulator setup"
2. Watch any recent tutorial (2023-2024)
3. The process takes about 10 minutes first time

## Summary

The emulator is the **safest way** to test your app before putting it on a real device. It's exactly what professional developers use during development!
