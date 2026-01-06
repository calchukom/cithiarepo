# Weather Forecast App - Quick Start Guide

## 🚀 Quick Start

### 1. Build & Run

1. Open the project in Android Studio
2. Click **Sync Now** if prompted
3. Select **Run → Run 'app'** or press **Shift+F10**
4. Choose your emulator or physical device
5. The app will automatically load weather for London

### 2. Search for a City

1. Type any city name in the search field (e.g., "Paris", "Tokyo", "New York")
2. Click the **Search** button or press **Enter**
3. Wait for the app to fetch weather data
4. View the weather information displayed in cards

## 📱 User Interface Guide

### Main Screen Sections

#### 1. Header

- App title and tagline
- Clean, centered design

#### 2. Search Bar

- Input field for city names
- Blue search button
- Supports keyboard enter key

#### 3. Main Weather Card (Gradient Blue-Orange)

Shows:

- **City Name** (large, bold text)
- **Country Code**
- **Temperature** (large display with °C)
- **Weather Icon** (from OpenWeatherMap)
- **Condition Description** (e.g., "Clear sky", "Light rain")
- **"Feels Like" Temperature**

#### 4. Details Grid (6 Cards)

```
┌─────────────┬─────────────┐
│  Humidity   │  Pressure   │
├─────────────┼─────────────┤
│ Wind Speed  │ Cloudiness  │
├─────────────┼─────────────┤
│  Min Temp   │  Max Temp   │
└─────────────┴─────────────┘
```

Each card displays:

- Parameter name (small, gray text)
- Value (large, bold, blue text)
- Unit (small, gray text)

## 🔧 Features & How to Use

### Search Functionality

- **Type city name** → e.g., "London", "paris", "NEW YORK"
- **Press Search button** or **Enter key**
- **Loading indicator** appears while fetching
- **Error message** appears if city not found

### Weather Information

| Display         | Meaning                        |
| --------------- | ------------------------------ |
| 22°C            | Current temperature in Celsius |
| Clear Sky       | Current weather condition      |
| Feels like 20°C | Perceived temperature          |
| 65%             | Humidity level                 |
| 1013 hPa        | Atmospheric pressure           |
| 4.5 m/s         | Wind speed                     |
| 10%             | Cloud coverage                 |

### Default Behavior

- **On App Start**: Loads weather for London
- **After Search**: Clears search field automatically
- **On Error**: Shows error message, hides weather cards

## 🎨 Design Features

### Modern UI Elements

- ✨ Gradient background on main weather card
- 🎯 Rounded corners with shadow effects
- 📱 Card-based responsive layout
- 🎨 Professional color scheme
- 🔵 Material Design 3 components

### Color Scheme

- **Primary**: Dodger Blue (#1E90FF)
- **Accent**: Dark Orange (#FF8C00)
- **Background**: Light Gray (#F5F7FA)
- **Text**: Dark Gray (#1A1A1A)

## 📊 Supported Cities

The app works with ANY city name. Examples:

- **Major Cities**: London, Paris, Tokyo, New York, Sydney
- **Small Towns**: Test with your local city
- **Different Countries**: Search by city name or "City, Country"

## ⚙️ Technical Details

### API Used

- **OpenWeatherMap** Free API
- **Real-time weather data**
- **Current conditions endpoint**
- **Metric units** (Celsius, meters/second, hPa)

### Technology Stack

- **Language**: Kotlin
- **Framework**: Android (AndroidX)
- **Networking**: Retrofit 2 + OkHttp
- **JSON Parsing**: Gson
- **Image Loading**: Glide
- **Async**: Kotlin Coroutines

## 🐛 Troubleshooting

### "Error fetching weather data"

- Check internet connection
- Verify city name spelling
- Try a major city (e.g., "London")
- Check if OpenWeatherMap API is accessible

### "Please enter a city name"

- Don't leave search field empty
- Type at least one character

### Weather icon not loading

- Check internet connection
- App requires HTTPS access to OpenWeatherMap CDN
- Icons load automatically from API

### App crashes on startup

- Clear app cache: **Settings → Apps → Assignment3 → Storage → Clear Cache**
- Uninstall and reinstall the app
- Check minimum API level (Android 5.0 or higher)

## 💡 Tips & Tricks

1. **Quick Search**: Press Enter key instead of clicking button
2. **Try Different Formats**:
   - "London" or "london" (case-insensitive)
   - "Paris, France"
   - "Tokyo, Japan"
3. **Check Details Card**: Scroll if needed to see all 6 detail cards
4. **Default City**: Restart app to return to London weather

## 📱 Device Requirements

- **Minimum Android**: 5.0 (API Level 24)
- **Target Android**: 15 (API Level 36)
- **Internet**: Required for API calls
- **RAM**: 2GB minimum recommended
- **Storage**: ~50MB free space

## 🔑 API Key Information

The app includes a free OpenWeatherMap API key:

- **Key**: `0f4ceee41d1af335acb2d370e9dfab20`
- **Tier**: Free (limited requests per minute)
- **Limit**: ~1000 calls/month

### To use your own API key:

1. Visit [openweathermap.org](https://openweathermap.org/api)
2. Sign up (free)
3. Get API key from dashboard
4. Open `MainActivity.kt`
5. Change `API_KEY = "your_key_here"`
6. Rebuild and run

## 📋 Permissions

The app requests:

- `INTERNET` - Required for API calls
- `ACCESS_NETWORK_STATE` - Optional, for network detection

These are necessary for fetching real-time weather data.

## 🎯 Next Steps

### For Development

- Modify colors in `res/values/colors.xml`
- Edit layout in `res/layout/activity_main.xml`
- Update API key in `MainActivity.kt`

### For Enhancement

- Add location-based weather
- Implement 5-day forecast
- Add multiple cities comparison
- Create settings screen
- Add dark mode theme

## ❓ FAQ

**Q: Can I search by coordinates?**
A: Currently, the app searches by city name. The API also supports coordinates (lat/lon) if you want to modify the code.

**Q: Does it work offline?**
A: No, internet connection is required to fetch weather data. Future versions could add local caching.

**Q: How often does data refresh?**
A: Data is fetched on demand when you search. Refresh by searching again.

**Q: Can I add more cities?**
A: Currently shows one city at a time. You can search different cities sequentially.

**Q: Is my data private?**
A: City queries are sent to OpenWeatherMap API. Check their privacy policy for details.

## 📞 Support

For bugs or questions:

1. Check the main README: `WEATHER_APP_README.md`
2. Review code comments in source files
3. Check Android Studio's Logcat for error messages
4. Verify internet connection and API key

---

**Happy Weather Tracking! 🌤️**
