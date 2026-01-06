# Weather Forecast App

A modern, professional Android weather application that retrieves real-time weather data using the OpenWeatherMap API. Built with Kotlin, XML layouts, and modern Android development practices.

## Features

### Main Features

- **Real-time Weather Data**: Fetches current weather from OpenWeatherMap API
- **City Search**: Search for any city to get its weather information
- **Professional UI**: Modern, gradient-based design with card layouts
- **Comprehensive Weather Info**: Displays temperature, conditions, humidity, pressure, wind speed, and more

### Weather Details Displayed

- **Current Temperature**: Large, easy-to-read temperature display
- **Weather Condition**: Icon and description of current weather (Sunny, Rainy, Cloudy, etc.)
- **Feels Like**: How the temperature actually feels
- **Humidity**: Current humidity percentage
- **Pressure**: Atmospheric pressure in hPa
- **Wind Speed**: Wind speed in m/s
- **Cloudiness**: Cloud coverage percentage
- **Min/Max Temperature**: Daily minimum and maximum temperatures

## Architecture

### Project Structure

```
app/src/main/java/com/example/assignment3/
├── MainActivity.kt              # Main activity with UI logic
├── api/
│   └── WeatherApiService.kt    # Retrofit API service interface
└── data/
    └── WeatherResponse.kt       # Data classes for API response

app/src/main/res/
├── layout/
│   └── activity_main.xml        # Modern XML layout
├── drawable/
│   ├── search_background.xml    # Search bar styling
│   ├── button_background.xml    # Button styling
│   └── gradient_background.xml  # Gradient for weather card
├── values/
│   ├── colors.xml               # Color palette
│   ├── strings.xml              # String resources
│   └── themes.xml               # App theme
```

## Technologies Used

### Core Android

- **Kotlin**: Modern programming language for Android
- **AndroidX**: Latest Android Support Library components
- **AppCompatActivity**: For backward compatibility
- **CardView**: Material Design card components for modern UI

### Networking & API

- **Retrofit 2.9.0**: REST API client
- **OkHttp 4.11.0**: HTTP client with logging interceptor
- **Gson 2.10.1**: JSON serialization/deserialization
- **Glide 4.15.1**: Image loading library for weather icons

### Asynchronous Programming

- **Kotlin Coroutines 1.7.3**: For non-blocking API calls
- **LiveData & Lifecycle**: Lifecycle-aware components

### UI Design

- **Material Design 3**: Modern Android design system
- **Gradient Backgrounds**: Professional visual design
- **Elevation & Shadows**: Modern card-based layout

## Setup Instructions

### Prerequisites

- Android Studio (Latest version)
- Minimum SDK: Android 5.0 (API 24)
- Target SDK: Android 15 (API 36)

### Installation

1. **Clone or open the project** in Android Studio
2. **Sync Gradle files**: Let Android Studio sync all dependencies
3. **Build the project**: Build → Make Project
4. **Run the app**: Click Run or use Shift+F10

### API Configuration

The app uses OpenWeatherMap's free API tier:

- **Base URL**: `https://api.openweathermap.org/data/2.5/`
- **API Key**: `0f4ceee41d1af335acb2d370e9dfab20` (included in code)
- **Endpoint**: `/weather` with query parameters (city, latitude/longitude, API key, units)

To use your own API key:

1. Visit [OpenWeatherMap](https://openweathermap.org/api)
2. Sign up for a free account
3. Get your API key from the dashboard
4. Replace the `API_KEY` constant in `MainActivity.kt`

## User Interface

### Layout Structure

**Header Section**

- App title: "Weather Forecast"
- Subtitle: "Get real-time weather information"

**Search Section**

- EditText for city name input
- Search button with primary blue color
- Enter key support for convenient searching

**Main Weather Card**

- Gradient background (Blue to Orange)
- Large temperature display
- Weather condition icon (loaded from OpenWeatherMap)
- Weather description
- "Feels like" temperature

**Details Grid**

- 6 detail cards in 3 rows × 2 columns format
- Humidity & Pressure (top row)
- Wind Speed & Cloudiness (middle row)
- Min Temp & Max Temp (bottom row)
- Each card shows value and unit

### Color Scheme

- **Primary Blue**: `#FF1E90FF` - Main action color
- **Secondary Light Blue**: `#FF87CEEB` - Accent text
- **Accent Orange**: `#FFFF8C00` - Gradient accent
- **Background Light**: `#FFF5F7FA` - App background
- **Card White**: `#FFFFFFFF` - Card backgrounds

## API Response Model

The app uses a comprehensive data model that maps OpenWeatherMap API responses:

```kotlin
WeatherResponse
├── Coordinates (latitude, longitude)
├── Weather (id, main, description, icon)
├── MainInfo (temperature, feels_like, temp_min, temp_max, pressure, humidity)
├── Wind (speed, degree, gust)
├── Clouds (cloudiness percentage)
└── SystemInfo (country, sunrise, sunset)
```

## Error Handling

- **Network Errors**: Displays user-friendly error messages
- **Invalid City**: Shows error if city is not found
- **Empty Input**: Toast notification if search field is empty
- **Loading State**: ProgressBar indicates ongoing API call
- **Auto-dismiss Cards**: Hides weather cards if an error occurs

## Permissions Required

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

## Performance Optimizations

1. **Coroutines**: All API calls run on background thread using Dispatchers.IO
2. **Image Caching**: Glide handles efficient image loading and caching
3. **Minimal Layout Inflation**: Uses findViewById (lightweight alternative)
4. **Lazy Visibility**: Views only show when data is available

## Features Demo

### Search Functionality

- Type any city name (e.g., "New York", "Tokyo", "Paris")
- Press search button or Enter key
- Weather updates in real-time

### Default Loading

- App loads weather for "London" on startup
- Demonstrates API integration and UI population

### Dynamic UI Updates

- Temperature displayed with large, readable font
- Weather icon changes based on conditions
- All values update reactively

## Future Enhancements

- Location-based weather using GPS
- Weather forecast (5-day, hourly predictions)
- Multiple city comparison
- Weather alerts and notifications
- Theme customization (dark mode)
- Unit conversion (Fahrenheit/Celsius, mph/m/s)
- Save favorite cities
- Offline support with caching

## Dependencies Summary

| Library    | Version    | Purpose          |
| ---------- | ---------- | ---------------- |
| Retrofit   | 2.9.0      | REST API calls   |
| OkHttp     | 4.11.0     | HTTP client      |
| Gson       | 2.10.1     | JSON parsing     |
| Glide      | 4.15.1     | Image loading    |
| Coroutines | 1.7.3      | Async operations |
| CardView   | Latest     | Modern UI cards  |
| Material3  | 2024.09.00 | Material Design  |

## Building & Running

### Debug Build

```bash
./gradlew assembleDebug
./gradlew installDebug
```

### Release Build

```bash
./gradlew assembleRelease
```

### Run on Emulator

```bash
./gradlew connectedAndroidTest
```

## Testing

The app can be tested with various cities:

- Major cities: London, New York, Tokyo, Paris
- Different climate zones: Dubai, Moscow, Sydney
- Small towns: Test API's city matching capability

## Troubleshooting

### API Key Issues

- Ensure the API key is valid and active
- Check OpenWeatherMap dashboard for rate limits

### Network Errors

- Verify internet connection
- Check device has network access
- Test with a known working WiFi connection

### Image Loading Issues

- Ensure weather icons load from OpenWeatherMap CDN
- Check Glide is properly initialized
- Verify HTTPS connection for icon URLs

## License

This project is part of Assignment 3 for educational purposes.

## Author

Created as a demonstration of modern Android development practices using:

- Kotlin language features
- XML-based UI design
- REST API integration
- Coroutines for async operations
- Material Design principles

## Contact & Support

For questions or improvements, please refer to the project documentation or Android development best practices.
