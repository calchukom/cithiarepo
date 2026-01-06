# 🌤️ Weather Forecast App - Visual Guide & Screenshots Reference

## App Interface Layout

### Main Screen (Loaded State)

```
┌────────────────────────────────────┐
│  ████████████████████████████████  │  Status Bar (Primary Blue)
├────────────────────────────────────┤
│                                    │
│     Weather Forecast              │
│   Get real-time weather info       │
│                                    │
├────────────────────────────────────┤
│  ┌──────────────────────────────┐  │
│  │ Search for city...      [🔍] │  │  Search Bar
│  └──────────────────────────────┘  │
│                                    │
├────────────────────────────────────┤
│ ┌────────────────────────────────┐ │
│ │  🌈 GRADIENT BACKGROUND        │ │
│ │                                │ │
│ │  📍 London, UK                │ │
│ │                                │ │
│ │     22°C    ⛅                │ │  Main Weather Card
│ │                                │ │
│ │  Scattered Clouds              │ │
│ │  Feels like 20°C               │ │
│ │                                │ │
│ └────────────────────────────────┘ │
│                                    │
├─── Details Grid ───────────────────┤
│  ┌──────────┬──────────┐           │
│  │ Humidity │ Pressure │           │
│  │   65%    │ 1013 hPa │           │
│  ├──────────┼──────────┤           │
│  │Wind Spd  │ Clouds   │           │
│  │ 4.5 m/s  │   10%    │           │
│  ├──────────┼──────────┤           │
│  │ Min Temp │ Max Temp │           │
│  │   18°C   │   25°C   │           │
│  └──────────┴──────────┘           │
│                                    │
└────────────────────────────────────┘
```

---

## Color Palette

### Primary Colors

```
Primary Blue      Secondary Blue     Accent Orange
┌─────────────┐  ┌──────────────┐   ┌─────────────┐
│  #1E90FF    │  │  #87CEEB    │   │  #FF8C00   │
│  (Main UI)  │  │  (Accents)  │   │  (Gradient) │
└─────────────┘  └──────────────┘   └─────────────┘
```

### Neutral Colors

```
Background      Card White      Text Dark      Text Light     Divider
┌────────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐
│  #F5F7FA   │  │ #FFFFFF  │  │ #1A1A1A  │  │ #666666  │  │ #DDDDDD  │
│  (Page BG) │  │ (Cards)  │  │ (Bold)   │  │ (Subtle) │  │ (Lines)  │
└────────────┘  └──────────┘  └──────────┘  └──────────┘  └──────────┘
```

---

## UI Components

### 1. Search Bar Component

```
┌─────────────────────────────────────┐
│  [Search for city...] [Search Button]│
└─────────────────────────────────────┘
  ↑                                   ↑
  EditText (White background)    Button (Blue)
  - Rounded corners (12dp)       - Rounded corners (10dp)
  - Border (1dp gray)            - White text
```

### 2. Main Weather Card

```
┌─────────────────────────────────────┐
│ 🌈 GRADIENT: Blue → Orange          │
│ ┌───────────────────────────────┐   │
│ │ Large City Name               │   │
│ │ (32sp, Bold, White)           │   │
│ │                               │   │
│ │ Country Code                  │   │
│ │ (14sp, Light Blue)            │   │
│ │                               │   │
│ │   Temperature    Weather Icon  │   │
│ │   (56sp, Bold)   (80x80)       │   │
│ │   White Text     From CDN      │   │
│ │                               │   │
│ │ Scattered Clouds              │   │
│ │ (18sp, Italic, White)         │   │
│ │                               │   │
│ │ Feels like 20°C               │   │
│ │ (14sp, Light Blue)            │   │
│ └───────────────────────────────┘   │
│ Elevation: 8dp                      │
│ Corner Radius: 16dp                 │
└─────────────────────────────────────┘
```

### 3. Detail Card (Repeating Grid)

```
┌──────────────┐
│ Humidity     │  (12sp, Gray, Label)
│              │
│    65        │  (24sp, Bold, Blue, Value)
│              │
│      %       │  (12sp, Gray, Unit)
└──────────────┘
Elevation: 4dp
Corners: 12dp
```

---

## User Flow Diagram

```
START
  ↓
[App Loads]
  ├→ Initialize views
  ├→ Setup Retrofit API
  ├→ Setup click listeners
  └→ Load default city (London)
  ↓
[Show Loading State]
  ├→ Loading Bar: VISIBLE
  ├→ Cards: HIDDEN
  └→ Error: HIDDEN
  ↓
[Fetch from API]
  ├→ API Request: GET /weather?q=London
  ├→ Network Call (IO Dispatcher)
  └→ Wait for response
  ↓
[Display Weather Data]
  ├→ Populate city name
  ├→ Update temperature
  ├→ Load weather icon via Glide
  ├→ Show all detail values
  ├→ Cards: VISIBLE
  └→ Loading Bar: HIDDEN
  ↓
[User Interaction]
  ├→ Type city name
  ├→ Click Search or Press Enter
  └→ Clear search field
  ↓
[Loop back to Load Weather]
  ↓
[On Error]
  ├→ Show error message
  ├→ Cards: HIDDEN
  └→ Loading Bar: HIDDEN
```

---

## Responsive Design

### Phone Portrait (Standard)

```
Full width: 360dp - 420dp
Main card: 100% width
Detail grid: 2 columns, equal width
Padding: 16dp on sides
```

### Tablet/Large Screen

```
Full width: 500dp+
Main card: 100% width (scales beautifully)
Detail grid: 2 columns (still optimal layout)
Padding: 24dp on sides (more spacious)
ScrollView: Handles longer content
```

### Text Scaling

```
App Title:        28sp (bold)
Subtitle:         14sp (regular)
City Name:        32sp (bold)
Temperature:      56sp (bold)
Weather Desc:     18sp (italic)
Detail Labels:    12sp (gray)
Detail Values:    24sp (bold)
Detail Units:     12sp (gray)
```

---

## State Machine

```
                    ┌──────────────────────┐
                    │   INITIAL STATE      │
                    │ (App Just Loaded)    │
                    └──────┬───────────────┘
                           │
                           ↓
        ┌──────────────────────────────────────┐
        │        LOADING STATE                 │
        │                                      │
        │ ✓ Show ProgressBar                  │
        │ ✓ Hide Error Message                │
        │ ✓ Hide Weather Cards                │
        │ ✓ Disable Search Button             │
        │ ✓ API Call in Progress              │
        └──────┬─────────────────┬────────────┘
               │                 │
         SUCCESS              FAILURE
          ↓                      ↓
    ┌─────────────────┐   ┌──────────────────┐
    │ SUCCESS STATE   │   │ ERROR STATE      │
    │                 │   │                  │
    │ ✓ Hide Progress │   │ ✓ Show Error Msg │
    │ ✓ Show Cards    │   │ ✓ Hide Cards     │
    │ ✓ Display Data  │   │ ✓ Hide Progress  │
    │ ✓ Load Icons    │   │ ✓ Enable Search  │
    │ ✓ Enable Search │   │ ✓ Retry Option  │
    └────────┬────────┘   └──────┬───────────┘
             │                   │
             └─── User Search ───┘
                   ↓
            [Back to LOADING]
```

---

## Network Request Visualization

### Successful Request

```
┌─────────────┐
│  MainActivity
└──────┬──────┘
       │ searchButton.onClick()
       ↓
┌──────────────────┐
│ Coroutine Launch │ (lifecycleScope)
└──────┬───────────┘
       │ withContext(Dispatchers.IO)
       ↓
┌──────────────────────────┐
│ Retrofit API Request      │
│ weatherApi.getWeatherBy   │
│ City("London", API_KEY)   │
└──────┬───────────────────┘
       │
       ↓
┌──────────────────────────────┐
│ OkHttp Client                 │
│ GET https://api.openweathermap
│    .org/data/2.5/weather      │
│    ?q=London&appid=...        │
└──────┬───────────────────────┘
       │
       ↓ [HTTPS Connection]
       │
┌──────────────────────────────┐
│ OpenWeatherMap API           │
│ Process Request              │
│ Return JSON Response         │
└──────┬───────────────────────┘
       │ [JSON Data]
       ↓
┌──────────────────────────────┐
│ Gson Deserializer            │
│ Parse JSON → WeatherResponse │
└──────┬───────────────────────┘
       │
       ↓ withContext(Dispatchers.Main)
       │
┌──────────────────────────────┐
│ MainActivity.displayWeather() │
│ Update all UI elements        │
└──────┬───────────────────────┘
       │
       ↓
┌──────────────────────────────┐
│ Glide Image Loader           │
│ Load weather icon from CDN   │
└──────┬───────────────────────┘
       │
       ↓
┌──────────────────────────────┐
│ User Sees Weather Data       │
└──────────────────────────────┘
```

---

## File Structure Tree

```
Assignment3/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/example/assignment3/
│   │   │   │   ├── MainActivity.kt                    ← Main Activity (266 lines)
│   │   │   │   ├── api/
│   │   │   │   │   └── WeatherApiService.kt          ← API Interface (17 lines)
│   │   │   │   └── data/
│   │   │   │       └── WeatherResponse.kt             ← Data Models (68 lines)
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   └── activity_main.xml              ← Main Layout (450 lines)
│   │   │   │   ├── drawable/
│   │   │   │   │   ├── search_background.xml          ← Search styling
│   │   │   │   │   ├── button_background.xml          ← Button styling
│   │   │   │   │   └── gradient_background.xml        ← Gradient effect
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml                     ← 10 color definitions
│   │   │   │   │   └── strings.xml                    ← 18 string resources
│   │   │   │   └── AndroidManifest.xml                ← Permissions + Config
│   │   │   └── themes.xml
│   │   └── test/
│   ├── build.gradle.kts                               ← Dependencies (updated)
│   └── proguard-rules.pro
├── gradle/
│   ├── libs.versions.toml                             ← Version management (updated)
│   └── wrapper/
├── settings.gradle.kts
├── build.gradle.kts
├── WEATHER_APP_README.md          ← Technical Documentation (300+ lines)
├── QUICK_START.md                 ← User Quick Start Guide (200+ lines)
├── CODE_STRUCTURE.md              ← Code Breakdown (200+ lines)
├── IMPLEMENTATION_GUIDE.md        ← Developer Guide (250+ lines)
└── SUMMARY.md                     ← Project Summary (200+ lines)
```

---

## Testing the App

### Test Cases

```
1. Search for London
   Expected: Shows London weather with temperature
   Result: ✅ Should display

2. Search for Paris
   Expected: Shows Paris weather
   Result: ✅ Should display

3. Search for invalid city "XYZ123"
   Expected: Error message
   Result: ✅ Should show error

4. Leave search field empty and click search
   Expected: Toast message "Please enter a city"
   Result: ✅ Should show toast

5. Press Enter on keyboard after typing city
   Expected: Same as clicking search button
   Result: ✅ Should work

6. Check weather icon loads
   Expected: Icon visible from OpenWeatherMap
   Result: ✅ Should load

7. Check temperature display
   Expected: Large, bold, centered number with °C
   Result: ✅ Should display properly

8. Check detail cards
   Expected: All 6 cards visible with values
   Result: ✅ Should show all
```

---

## Configuration Quick Reference

### API Configuration

```
BASE_URL: https://api.openweathermap.org/data/2.5/
ENDPOINT: /weather
API_KEY: 0f4ceee41d1af335acb2d370e9dfab20
UNITS: metric (Celsius, m/s, hPa)
```

### Android Configuration

```
Min SDK: 24 (Android 5.0)
Target SDK: 36 (Android 15)
Compile SDK: 36
Kotlin: 2.0.21
```

### Key Dependencies

```
Retrofit: 2.9.0
OkHttp: 4.11.0
Gson: 2.10.1
Glide: 4.15.1
Coroutines: 1.7.3
CardView: Latest
Material3: 2024.09.00
```

---

## Common Customizations

### Change Primary Color

```xml
<!-- colors.xml -->
<color name="primary_blue">#FF0066FF</color>
```

### Change Default City

```kotlin
// MainActivity.kt line ~54
loadWeather("Paris")  // Instead of "London"
```

### Change Temperature Unit

```kotlin
// MainActivity.kt
@Query("units") units: String = "imperial"  // For Fahrenheit
```

### Add Logging

```kotlin
// In setupRetrofit()
val logging = HttpLoggingInterceptor().apply {
    level = HttpLoggingInterceptor.Level.BODY
}
val okHttp = OkHttpClient.Builder().addInterceptor(logging).build()
```

---

## Keyboard Shortcuts for Development

| Action           | Shortcut       |
| ---------------- | -------------- |
| Build Project    | Ctrl+F9        |
| Run App          | Shift+F10      |
| Debug App        | Shift+F9       |
| Rebuild          | Ctrl+F10       |
| Sync Gradle      | Ctrl+Shift+I   |
| Reformat Code    | Ctrl+Alt+L     |
| Organize Imports | Ctrl+Alt+O     |
| Run Tests        | Ctrl+Shift+F10 |

---

## Troubleshooting Visual Guide

### Issue: "Error fetching weather data"

```
Check:
├── ✓ Internet connection
├── ✓ WiFi is enabled
├── ✓ City name spelled correctly
├── ✓ API key is valid
└── ✓ OpenWeatherMap API is accessible
```

### Issue: Weather icon not loading

```
Check:
├── ✓ Internet connection (for CDN)
├── ✓ Glide library is added
├── ✓ HTTPS connection available
└── ✓ Icon URL format correct
```

### Issue: App crashes on startup

```
Check:
├── ✓ Dependencies synced
├── ✓ Minimum API level ≥ 24
├── ✓ No NPE in onCreate()
├── ✓ Check Logcat for detailed error
└── ✓ Clear cache and rebuild
```

---

This visual guide provides everything you need to understand, use, and customize the Weather Forecast App!
