package com.personal.weatherapp.domain.repository

import com.personal.weatherapp.domain.model.HomeWeather

interface WeatherRepository {
    suspend fun getHomeWeather(lat: Double, lon: Double, cityName: String): HomeWeather
}
