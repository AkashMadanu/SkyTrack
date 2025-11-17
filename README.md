# SkyTrack - Real-Time Flight Status App

A professional Android application that fetches and displays live flight information using the AviationStack API.

## 📱 Features

- **Real-time Flight Status** - Search any flight by IATA code (e.g., UA123)
- **Clean MVVM Architecture** - Professional code organization
- **Live Data Updates** - Reactive UI with LiveData
- **Error Handling** - Comprehensive network and validation error handling
- **Material Design** - Modern, beautiful UI
- **Offline Support** - Graceful error messages

## 🛠️ Technologies Used

- **Language:** Java 17+
- **Architecture:** MVVM + Repository Pattern
- **Networking:** Retrofit 2 + Gson
- **UI:** Material Design Components
- **API:** AviationStack REST API
- **Min SDK:** 26 (Android 8.0)
- **Target SDK:** 34 (Android 14)

## 📁 Project Structure

```
SkyTrack/
├── app/src/main/
│   ├── java/com/akash/skytrack/
│   │   ├── ui/                      # Activities
│   │   │   ├── MainActivity.java
│   │   │   └── ResultActivity.java
│   │   ├── viewmodel/               # ViewModels
│   │   │   └── FlightViewModel.java
│   │   ├── repository/              # Data layer
│   │   │   └── FlightRepository.java
│   │   ├── network/                 # API layer
│   │   │   ├── ApiClient.java
│   │   │   └── ApiService.java
│   │   ├── model/                   # Data models
│   │   │   ├── Flight.java
│   │   │   └── ApiResponse.java
│   │   └── utils/                   # Utilities
│   │       ├── Constants.java
│   │       └── InputValidator.java
│   └── res/                         # Resources
│       ├── layout/
│       │   ├── activity_main.xml
│       │   └── activity_result.xml
│       └── values/
│           ├── strings.xml
│           └── colors.xml
└── build.gradle
```

## 🚀 Setup Instructions

### Prerequisites

1. **Java JDK 17+** - Already installed ✅
2. **Android SDK** - Command line tools installed ✅
3. **VS Code** with Java & Android extensions

### Installation Steps

1. **Clone/Open Project**
   ```powershell
   cd C:\Users\Akash\OneDrive\Desktop\UA\SkyTrack
   ```

2. **Install Android SDK (if needed)**
   - SDK location: `C:\Users\Akash\OneDrive\Desktop\commandlinetools-win-13114758_latest`
   - Already configured in `local.properties`

3. **Build the Project**
   
   Since Android Studio is not available, the project is ready to be opened with Android Studio later or built with Gradle once Android SDK platform tools are installed.

## 📲 How to Test

### Option 1: Install Android Studio (Recommended)
1. Download Android Studio from https://developer.android.com/studio
2. Open this project in Android Studio
3. Let it download required SDK components
4. Click Run or Build APK

### Option 2: Command Line (Requires full SDK)
```powershell
# Build debug APK
.\gradlew assembleDebug

# Output: app/build/outputs/apk/debug/app-debug.apk
```

## 🎯 How It Works

### User Flow

```
1. User opens app → MainActivity
2. Enter flight number (e.g., "UA123")
3. Click "CHECK FLIGHT STATUS"
4. App validates input
5. ViewModel triggers Repository
6. Repository calls AviationStack API
7. JSON response → parsed to Flight model
8. ViewModel updates LiveData
9. Navigate to ResultActivity
10. Display flight details
```

### Architecture Flow

```
View (Activity) ←→ ViewModel ←→ Repository ←→ API Service ←→ AviationStack API
                     ↓
                 LiveData (observes changes)
```

## 🔑 API Configuration

API Key: `3604b7a55b65a77054f1af449a6e6df1`  
Provider: AviationStack (Free Tier)  
Endpoint: `https://api.aviationstack.com/v1/flights`

## 📝 Example API Request

```
GET https://api.aviationstack.com/v1/flights?access_key=3604b7a55b65a77054f1af449a6e6df1&flight_iata=UA123
```

## ✨ Key Features Implemented

### 1. Input Validation
- Format: 2-3 letters + numbers (e.g., UA123)
- Length: 4-8 characters
- Auto-uppercase conversion

### 2. Error Handling
- Invalid input → User-friendly message
- Network error → "Check internet connection"
- Flight not found → "Flight not found"
- API limit → "Service temporarily unavailable"

### 3. Data Transformation
- ISO 8601 datetime → "10:00 AM"
- Status codes → User-friendly text with emojis
- Color-coded status (green, blue, orange, red)

### 4. UI/UX
- Material Design cards
- Loading indicator during API calls
- Error messages display
- Smooth navigation
- Portrait mode locked

## 📱 Screenshots (Expected)

### MainActivity (Search Screen)
- Clean input field
- Search button
- Example flight codes
- Loading indicator

### ResultActivity (Details Screen)
- Flight number and airline
- Color-coded status
- Departure details (airport, gate, time)
- Arrival details (airport, gate, time)

## 🧪 Testing

### Manual Test Cases

1. **Valid Flight**
   - Input: "UA123"
   - Expected: Shows flight details

2. **Invalid Format**
   - Input: "123" or "ABCD"
   - Expected: Error message

3. **No Internet**
   - Disable WiFi/data
   - Expected: "Check internet connection"

4. **Flight Not Found**
   - Input: "ZZ9999"
   - Expected: "Flight not found"

## 📊 Resume Talking Points

> "I developed SkyTrack, a real-time flight tracking Android app using Java and MVVM architecture. The app integrates with the AviationStack REST API using Retrofit, implements clean separation of concerns with Repository pattern, and provides a professional Material Design interface. I handled all networking asynchronously, implemented comprehensive error handling, and used LiveData for reactive UI updates."

### Technical Skills Demonstrated
- Java OOP & Design Patterns
- Android SDK & Lifecycle Management
- REST API Integration (Retrofit)
- MVVM Architecture
- Asynchronous Programming
- JSON Parsing (Gson)
- Material Design UI/UX
- Error Handling & Validation
- Git & Version Control

## 🔧 Build Configuration

### Dependencies
- AndroidX AppCompat
- Material Components
- Lifecycle ViewModel & LiveData
- Retrofit 2
- Gson Converter
- OkHttp Logging Interceptor

### Build Variants
- **Debug:** Development build with logging
- **Release:** Production build (minified)

## 📄 License

This project is created for educational and portfolio purposes.

## 👤 Author

**Madanu Akash**  
Project: SkyTrack Flight Status App  
Date: November 2025

---

## 🚀 Next Steps to Complete

1. **Install Android Studio** (easiest path)
2. **Open this project** in Android Studio
3. **Sync Gradle** - will download all dependencies
4. **Run on emulator or device**
5. **Build APK** for distribution

**Alternative:** Use command line once Android SDK platforms are fully installed via sdkmanager.

---

**Project Status:** ✅ Code Complete | 📦 Ready for Build | 🎯 Resume-Ready
