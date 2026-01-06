package com.example.assignment3

import android.os.Bundle
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import androidx.cardview.widget.CardView
import androidx.lifecycle.lifecycleScope
import android.widget.EditText
import com.bumptech.glide.Glide
import com.example.assignment3.api.WeatherAPIClient
import com.example.assignment3.data.WeatherDataSchema
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var submitQueryButton: ImageView
    private lateinit var dataFetchProgress: ProgressBar
    private lateinit var statusMessageDisplay: TextView
    private lateinit var primaryDataCard: CardView
    
    // Weather info views
    private lateinit var cityNameTextView: TextView
    private lateinit var countryTextView: TextView
    private lateinit var temperatureTextView: TextView
    private lateinit var weatherDescriptionTextView: TextView
    private lateinit var feelsLikeTextView: TextView
    private lateinit var weatherIconImageView: ImageView
    
    // Details views
    private lateinit var humidityTextView: TextView
    private lateinit var pressureTextView: TextView
    private lateinit var windSpeedTextView: TextView
    private lateinit var cloudinessTextView: TextView
    private lateinit var minTempTextView: TextView
    private lateinit var maxTempTextView: TextView
    
    private lateinit var weatherAPIClient: WeatherAPIClient
    // Weatherstack API credentials - Updated for teal theme
    private val API_KEY = "98a877b52d27de24c27447fc3329a64a"
    private val BASE_URL = "https://api.weatherstack.com/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        buildUserInterface()
        configureWeatherAPI()
        attachEventHandlers()
        
        // Load default city on startup
        retrieveWeatherData("London")
    }

    /**
     * Build and initialize all UI components with view bindings
     */
    private fun buildUserInterface() {
        submitQueryButton = findViewById(R.id.searchButton)
        dataFetchProgress = findViewById(R.id.loadingProgressBar)
        statusMessageDisplay = findViewById(R.id.errorTextView)
        primaryDataCard = findViewById(R.id.mainWeatherCard)
        
        cityNameTextView = findViewById(R.id.cityNameTextView)
        countryTextView = findViewById(R.id.countryTextView)
        temperatureTextView = findViewById(R.id.temperatureTextView)
        weatherDescriptionTextView = findViewById(R.id.weatherDescriptionTextView)
        feelsLikeTextView = findViewById(R.id.feelsLikeTextView)
        weatherIconImageView = findViewById(R.id.weatherIconImageView)
        
        humidityTextView = findViewById(R.id.humidityTextView)
        pressureTextView = findViewById(R.id.pressureTextView)
        windSpeedTextView = findViewById(R.id.windSpeedTextView)
        cloudinessTextView = findViewById(R.id.cloudinessTextView)
        minTempTextView = findViewById(R.id.minTempTextView)
        maxTempTextView = findViewById(R.id.maxTempTextView)
    }

    /**
     * Configure Retrofit HTTP client for weather API communication
     */
    private fun configureWeatherAPI() {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        
        weatherAPIClient = retrofit.create(WeatherAPIClient::class.java)
    }

    /**
     * Attach event handlers and listeners for user interactions
     */
    private fun attachEventHandlers() {
        submitQueryButton.setOnClickListener {
            showSearchDialog()
        }
    }

    /**
     * Show search dialog modal for city input
     */
    private fun showSearchDialog() {
        val searchInput = EditText(this)
        searchInput.hint = getString(R.string.search_city)
        searchInput.inputType = android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
        
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.search))
            .setView(searchInput)
            .setPositiveButton("Search") { _, _ ->
                val cityName = searchInput.text.toString().trim()
                if (cityName.isEmpty()) {
                    Toast.makeText(
                        this,
                        getString(R.string.please_enter_city),
                        Toast.LENGTH_SHORT
                    ).show()
                } else {
                    retrieveWeatherData(cityName)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    /**
     * Retrieve weather data from API for specified location
     * @param cityName Name of city to fetch weather for
     */
    private fun retrieveWeatherData(cityName: String) {
        lifecycleScope.launch {
            try {
                showProgressIndicator(true)
                clearErrorNotification()
                
                val responseData = withContext(Dispatchers.IO) {
                    weatherAPIClient.getWeatherByCity(API_KEY, cityName)
                }
                
                renderWeatherDisplay(responseData)
                showProgressIndicator(false)
                
            } catch (e: Exception) {
                showProgressIndicator(false)
                val errorMsg = if (e.message?.contains("401") == true || e.message?.contains("unauthorized") == true) {
                    "API Key is invalid or expired"
                } else {
                    "${getString(R.string.error_fetching_weather)}: ${e.message}"
                }
                showErrorNotification(errorMsg)
                primaryDataCard.visibility = android.view.View.GONE
            }
        }
    }

    /**
     * Render weather information and location details on the UI
     * @param response WeatherDataSchema containing weather and location data
     */
    private fun renderWeatherDisplay(response: WeatherDataSchema) {
        // Main weather info from Weatherstack API
        cityNameTextView.text = response.locationInfo.cityName
        countryTextView.text = response.locationInfo.country
        
        temperatureTextView.text = response.currentWeather.temperature.toString()
        
        val description = response.currentWeather.weatherDescriptions.firstOrNull()?.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(Locale.getDefault()) else it.toString()
        } ?: "N/A"
        weatherDescriptionTextView.text = description
        
        feelsLikeTextView.text = "Feels like ${response.currentWeather.feelslike}°C"
        
        // Load weather icon from Weatherstack
        val iconUrl = response.currentWeather.weatherIcons.firstOrNull()
        if (!iconUrl.isNullOrEmpty()) {
            Glide.with(this)
                .load(iconUrl)
                .into(weatherIconImageView)
        }
        
        // Details
        humidityTextView.text = "${response.currentWeather.humidity}%"
        pressureTextView.text = "${response.currentWeather.pressure} mb"
        windSpeedTextView.text = "${response.currentWeather.windSpeed} km/h"
        cloudinessTextView.text = "${response.currentWeather.cloudcover}%"
        minTempTextView.text = "Min: ${response.currentWeather.temperature}°C"
        maxTempTextView.text = "Max: ${response.currentWeather.temperature}°C"
        
        // Show main card
        primaryDataCard.visibility = android.view.View.VISIBLE
    }

    /**
     * Display or hide the loading progress indicator during data fetch
     * @param show true to display loading state, false to hide
     */
    private fun showProgressIndicator(show: Boolean) {
        dataFetchProgress.visibility = if (show) android.view.View.VISIBLE else android.view.View.GONE
    }

    /**
     * Display error message to user on UI
     * @param message Error message text to display
     */
    private fun showErrorNotification(message: String) {
        statusMessageDisplay.text = message
        statusMessageDisplay.visibility = android.view.View.VISIBLE
    }

    /**
     * Clear any displayed error message from UI
     */
    private fun clearErrorNotification() {
        statusMessageDisplay.visibility = android.view.View.GONE
    }
}
