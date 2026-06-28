package com.personal.weatherapp.ui.model

import com.personal.weatherapp.domain.model.WeatherCondition

data class WeatherMetric(
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val value: String,
    val label: String,
)

data class HourlyForecast(
    val time: String,
    val condition: WeatherCondition,
    val tempLow: Int,
    val tempHigh: Int,
    val rainChance: Int,
)

data class DailyForecast(
    val day: String,
    val condition: WeatherCondition,
    val tempLow: Int,
    val tempHigh: Int,
    val rainChance: Int?,
)

data class CurrentWeatherUi(
    val city: String,
    val date: String,
    val temperature: Int,
    val condition: WeatherCondition,
    val conditionLabel: String,
    val metrics: List<WeatherMetric>,
    val pageCount: Int,
    val currentPage: Int,
)

data class HomeScreenUi(
    val currentWeather: CurrentWeatherUi,
    val hourlyForecasts: List<HourlyForecast>,
    val dailyForecasts: List<DailyForecast>,
)
