package com.example.assignment3.api

import com.example.assignment3.data.WeatherDataSchema
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherAPIClient {
    /**
     * Retrieves environmental data by city name
     * @param apiKey Service authentication token
     * @param cityName Location city identifier
     * @param units Data measurement standard (metric)
     * @return Weather schema with location and current conditions
     */
    @GET("current")
    suspend fun getWeatherByCity(
        @Query("access_key") apiKey: String,
        @Query("query") cityName: String,
        @Query("units") units: String = "m"
    ): WeatherDataSchema

    /**
     * Retrieves environmental data by coordinate position
     * @param apiKey Service authentication token
     * @param query Geographical coordinate string
     * @param units Data measurement standard (metric)
     * @return Weather schema with location and current conditions
     */
    @GET("current")
    suspend fun getWeatherByCoordinates(
        @Query("access_key") apiKey: String,
        @Query("query") query: String,
        @Query("units") units: String = "m"
    ): WeatherDataSchema
}
