package com.personal.weatherapp.data.repository

import com.personal.weatherapp.data.mapper.WeatherDtoMapper
import com.personal.weatherapp.data.remote.OpenWeatherApi
import com.personal.weatherapp.domain.model.HomeWeather
import com.personal.weatherapp.domain.repository.WeatherRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope

class WeatherRepositoryImpl(
    private val api: OpenWeatherApi,
    private val apiKey: String,
) : WeatherRepository {

    override suspend fun getHomeWeather(
        lat: Double,
        lon: Double,
        cityName: String,
    ): HomeWeather = coroutineScope {
        val currentDeferred = async { api.getCurrentWeather(lat, lon, apiKey = apiKey) }
        val hourlyDeferred = async { api.getHourlyForecast(lat, lon, apiKey = apiKey) }
        val dailyDeferred = async { api.getDailyForecast(lat, lon, apiKey = apiKey) }

        val currentResponse = currentDeferred.await()
        val hourlyResponse = hourlyDeferred.await()
        val dailyResponse = dailyDeferred.await()

        val current = currentResponse.data.firstOrNull()
            ?: error("Current weather data is empty")

        WeatherDtoMapper.toHomeWeather(
            cityName = cityName,
            timezone = currentResponse.timezone,
            current = current,
            hourly = hourlyResponse.data,
            daily = dailyResponse.data,
        )
    }
}
