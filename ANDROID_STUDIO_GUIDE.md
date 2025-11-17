# 🚀 Quick Start Guide - Android Studio

## Step 1: Open Project

1. **Launch Android Studio**
   - Find it in Start Menu or Desktop

2. **Open Your Project**
   - Click: **"Open"** (on welcome screen)
   - OR: `File → Open`
   - Navigate to: `C:\Users\Akash\OneDrive\Desktop\UA\SkyTrack`
   - Click **"OK"**

3. **Wait for Gradle Sync**
   - Bottom status bar will show: "Gradle sync in progress..."
   - **IMPORTANT:** Wait for this to finish (2-5 minutes)
   - You'll see: "BUILD SUCCESSFUL" or "Gradle sync finished"

---

## Step 2: Set Up Android Emulator

1. **Open Device Manager**
   - Click the phone icon in top toolbar
   - OR: `Tools → Device Manager`

2. **Create Virtual Device**
   - Click **"Create Device"**
   - Select: **Pixel 6** (or any Phone)
   - Click **"Next"**

3. **Select System Image**
   - Choose: **Tiramisu** (API 33) or **UpsideDownCake** (API 34)
   - Click **"Download"** next to it (if needed)
   - Wait for download
   - Click **"Next"**

4. **Finish Setup**
   - Name: "Pixel 6 API 33" (or leave default)
   - Click **"Finish"**

---

## Step 3: Run the App

1. **Select Device**
   - Top toolbar: Device dropdown → Select your emulator

2. **Click Run**
   - Green play button ▶️ in toolbar
   - OR press: `Shift + F10`
   - OR: `Run → Run 'app'`

3. **Wait for Emulator**
   - Emulator window will open
   - Android will boot up (1-2 minutes first time)
   - App will automatically install and launch

4. **Test the App!**
   - Enter flight number: **UA123**
   - Click "CHECK FLIGHT STATUS"
   - See live flight data!

---

## 🐛 If You See Errors

### "SDK not found" or "Gradle error"
- `File → Settings → Appearance & Behavior → System Settings → Android SDK`
- Make sure SDK path is set
- Install any missing components

### "Build failed"
- `Build → Clean Project`
- `Build → Rebuild Project`

### Emulator won't start
- `Tools → Device Manager → Click ⋮ → Cold Boot Now`

---

## 📸 What You'll See

### In Emulator:
1. **MainActivity** - Search screen with input field
2. Enter flight code (UA123, AA456, DL789)
3. **ResultActivity** - Flight details with:
   - Flight number and airline
   - Status (color-coded)
   - Departure airport, gate, time
   - Arrival airport, gate, time

---

## 🎯 Quick Actions in Android Studio

| Action | Shortcut |
|--------|----------|
| Run app | `Shift + F10` |
| Build APK | `Build → Build APK` |
| Clean project | `Build → Clean Project` |
| Sync Gradle | `File → Sync Project with Gradle Files` |

---

## ✅ Success Checklist

- [ ] Project opened in Android Studio
- [ ] Gradle sync completed (no red errors)
- [ ] Emulator created
- [ ] App running in emulator
- [ ] Can search for flights
- [ ] API returns data

---

## 📱 To Build APK (After Testing)

1. `Build → Build Bundle(s) / APK(s) → Build APK(s)`
2. Wait for "BUILD SUCCESSFUL"
3. Click "locate" in notification
4. APK location: `app/build/outputs/apk/debug/app-debug.apk`

---

**Ready? Open Android Studio and follow Step 1!** 🚀

Let me know when you:
- Open the project
- See any errors
- Need help with emulator
- Successfully run the app!
