# 🚀 VS Code Android Development - Complete Setup

## Option A: Quick Setup with Android Studio (RECOMMENDED)

**Why?** Android Studio includes everything (emulator, SDK, AVD manager) pre-configured.

**You already have it installed!** Just use it for:
1. Running emulator
2. Building APK

**VS Code for:** Writing/editing code (which you've been doing!)

---

## Option B: VS Code Only Setup (Advanced - Takes 1-2 hours)

If you really want to avoid Android Studio GUI:

### Step 1: Fix SDK Structure

Your command line tools need to be in a specific location:

```powershell
# Create proper SDK structure
mkdir C:\Android\Sdk\cmdline-tools\latest -Force
Move-Item "C:\Users\Akash\OneDrive\Desktop\commandlinetools-win-13114758_latest\cmdline-tools\*" "C:\Android\Sdk\cmdline-tools\latest\"

# Set environment variable
[System.Environment]::SetEnvironmentVariable('ANDROID_HOME', 'C:\Android\Sdk', 'User')
$env:ANDROID_HOME = "C:\Android\Sdk"
```

### Step 2: Install SDK Components

```powershell
cd C:\Android\Sdk\cmdline-tools\latest\bin

# Accept licenses
.\sdkmanager.bat --licenses

# Install essentials
.\sdkmanager.bat "platform-tools"
.\sdkmanager.bat "platforms;android-33"
.\sdkmanager.bat "build-tools;33.0.0"
.\sdkmanager.bat "emulator"
.\sdkmanager.bat "system-images;android-33;google_apis;x86_64"
```

### Step 3: Create Emulator (AVD)

```powershell
cd C:\Android\Sdk\cmdline-tools\latest\bin

# Create emulator
.\avdmanager.bat create avd -n Pixel6 -k "system-images;android-33;google_apis;x86_64" -d "pixel_6"
```

### Step 4: Install VS Code Extensions

```
1. Android iOS Emulator (diemasmichiels.emulate)
2. AVD Manager (toroxx.vscode-avdmanager)
```

### Step 5: Configure VS Code

Create `.vscode/settings.json`:
```json
{
  "android.sdk.path": "C:\\Android\\Sdk",
  "android.emulator.path": "C:\\Android\\Sdk\\emulator\\emulator.exe"
}
```

### Step 6: Run from VS Code

```powershell
# Start emulator
C:\Android\Sdk\emulator\emulator.exe -avd Pixel6

# Build and install APK (in another terminal)
cd C:\Users\Akash\OneDrive\Desktop\UA\SkyTrack
.\gradlew.bat assembleDebug
C:\Android\Sdk\platform-tools\adb.exe install app\build\outputs\apk\debug\app-debug.apk
```

---

## 🎯 My Recommendation:

### **Hybrid Approach** (Best of Both Worlds):

1. **Use Android Studio for:**
   - Running/managing emulator (it just works!)
   - Building APK (one click)
   - First-time testing

2. **Use VS Code for:**
   - Writing/editing code (you're already doing this!)
   - File management
   - Git operations

### How:
1. Keep both installed
2. Edit code in VS Code
3. When ready to test → Switch to Android Studio → Click Run
4. See app in emulator
5. Switch back to VS Code to continue coding

---

## ⏱️ Time Comparison:

| Method | Setup Time | Complexity | Success Rate |
|--------|-----------|------------|--------------|
| **Android Studio Only** | 5 min | Easy | 99% |
| **Hybrid (VS Code + AS)** | 10 min | Easy | 95% |
| **VS Code Only** | 1-2 hours | Hard | 60% |

---

## 🤔 Which Do You Want?

**A)** Use Android Studio (you already have it) - **FASTEST**

**B)** Hybrid (code in VS Code, run in Android Studio) - **BEST**

**C)** Pure VS Code setup (I'll guide you through all commands) - **TAKES TIME**

Let me know!
