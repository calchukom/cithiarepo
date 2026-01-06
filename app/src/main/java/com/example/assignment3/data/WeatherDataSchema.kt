package com.example.assignment3.data

import com.google.gson.annotations.SerializedName

// Core weather data model for environmental conditions
data class WeatherDataSchema(
    @SerializedName("location")
    val locationInfo: LocationInfo,
    @SerializedName("current")
    val currentWeather: CurrentWeather
)

// Location and geographical metadata
data class LocationInfo(
    @SerializedName("name")
    val cityName: String,
    @SerializedName("country")
    val country: String,
    @SerializedName("region")
    val region: String,
    @SerializedName("lat")
    val latitude: String,
    @SerializedName("lon")
    val longitude: String,
    @SerializedName("timezone_id")
    val timezoneId: String,
    @SerializedName("localtime")
    val localtime: String,
    @SerializedName("utc_offset")
    val utcOffset: String
)

// Real-time environmental and atmospheric data
data class CurrentWeather(
    @SerializedName("observation_time")
    val observationTime: String,
    @SerializedName("temperature")
    val temperature: Int,
    @SerializedName("weather_code")
    val weatherCode: Int,
    @SerializedName("weather_icons")
    val weatherIcons: List<String>,
    @SerializedName("weather_descriptions")
    val weatherDescriptions: List<String>,
    @SerializedName("wind_speed")
    val windSpeed: Int,
    @SerializedName("wind_degree")
    val windDegree: Int,
    @SerializedName("wind_dir")
    val windDir: String,
    @SerializedName("pressure")
    val pressure: Int,
    @SerializedName("precip")
    val precip: Int,
    @SerializedName("humidity")
    val humidity: Int,
    @SerializedName("cloudcover")
    val cloudcover: Int,
    @SerializedName("feelslike")
    val feelslike: Int,
    @SerializedName("uv_index")
    val uvIndex: Int,
    @SerializedName("visibility")
    val visibility: Int
)

// Legacy support data structures
data class Coordinates(
    @SerializedName("lon")
    val longitude: Double,
    @SerializedName("lat")
    val latitude: Double
)

data class Weather(
    @SerializedName("id")
    val id: Int,
    @SerializedName("main")
    val main: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("icon")
    val icon: String
)

data class MainInfo(
    @SerializedName("temperature")
    val temperature: Int,
    @SerializedName("feelslike")
    val feelsLike: Int,
    @SerializedName("temp_min")
    val tempMin: Int = 0,
    @SerializedName("temp_max")
    val tempMax: Int = 0,
    @SerializedName("pressure")
    val pressure: Int,
    @SerializedName("humidity")
    val humidity: Int
)

data class Wind(
    @SerializedName("wind_speed")
    val speed: Int,
    @SerializedName("wind_degree")
    val degree: Int = 0,
    @SerializedName("gust")
    val gust: Double? = null
)

data class Clouds(
    @SerializedName("all")
    val cloudiness: Int
)

data class SystemInfo(
    @SerializedName("country")
    val country: String,
    @SerializedName("sunrise")
    val sunrise: Long,
    @SerializedName("sunset")
    val sunset: Long
)
