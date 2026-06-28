package com.personal.weatherapp.domain.usecase

import com.personal.weatherapp.domain.model.HomeWeather
import com.personal.weatherapp.domain.repository.WeatherRepository

class GetHomeWeatherUseCase(
    private val weatherRepository: WeatherRepository,
) {
    suspend operator fun invoke(
        lat: Double,
        lon: Double,
        cityName: String,
    ): Result<HomeWeather> = runCatching {
        weatherRepository.getHomeWeather(lat, lon, cityName)
    }
}
