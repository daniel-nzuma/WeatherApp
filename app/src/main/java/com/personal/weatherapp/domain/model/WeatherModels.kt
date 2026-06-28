package com.personal.weatherapp.domain.model

enum class WeatherCondition {
    HeavyRain,
    Rain,
    PartlyCloudy,
    Sunny,
    Cloudy,
}

data class WeatherMetrics(
    val windSpeedKmh: Double,
    val rainChancePercent: Int,
    val pressureMbar: Int,
    val humidityPercent: Int,
)

data class CurrentWeather(
    val cityName: String,
    val epochSeconds: Long,
    val timezone: String,
    val temperatureC: Double,
    val condition: WeatherCondition,
    val conditionDescription: String,
    val metrics: WeatherMetrics,
)

data class HourlyWeather(
    val epochSeconds: Long,
    val condition: WeatherCondition,
    val temperatureC: Double,
    val feelsLikeC: Double,
    val rainChancePercent: Int,
)

data class DailyWeather(
    val epochSeconds: Long,
    val condition: WeatherCondition,
    val tempMinC: Double,
    val tempMaxC: Double,
    val rainChancePercent: Int?,
)

data class HomeWeather(
    val current: CurrentWeather,
    val hourly: List<HourlyWeather>,
    val daily: List<DailyWeather>,
)
