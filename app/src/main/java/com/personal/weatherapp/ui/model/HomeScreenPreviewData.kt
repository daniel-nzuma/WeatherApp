package com.personal.weatherapp.ui.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeviceThermostat
import androidx.compose.material.icons.outlined.NearMe
import androidx.compose.material.icons.outlined.Umbrella
import androidx.compose.material.icons.outlined.WaterDrop
import com.personal.weatherapp.domain.model.WeatherCondition

object WeatherMetricIcons {
    val wind = Icons.Outlined.NearMe
    val rain = Icons.Outlined.Umbrella
    val pressure = Icons.Outlined.DeviceThermostat
    val humidity = Icons.Outlined.WaterDrop
}

val previewHomeScreenUi = HomeScreenUi(
    currentWeather = CurrentWeatherUi(
        city = "Nairobi",
        date = "Sunday | Nov 14",
        temperature = 24,
        condition = WeatherCondition.HeavyRain,
        conditionLabel = "Heavy rain",
        pageCount = 1,
        currentPage = 0,
        metrics = listOf(
            WeatherMetric(WeatherMetricIcons.wind, "3.7 km/h", "Wind"),
            WeatherMetric(WeatherMetricIcons.rain, "74%", "Chance of rain"),
            WeatherMetric(WeatherMetricIcons.pressure, "1010 mbar", "Pressure"),
            WeatherMetric(WeatherMetricIcons.humidity, "83%", "Humidity 83%"),
        ),
    ),
    hourlyForecasts = listOf(
        HourlyForecast("Now", WeatherCondition.HeavyRain, 20, 24, 74),
        HourlyForecast("10:00", WeatherCondition.HeavyRain, 20, 24, 74),
        HourlyForecast("11:00", WeatherCondition.HeavyRain, 20, 24, 74),
        HourlyForecast("12:00", WeatherCondition.HeavyRain, 20, 24, 74),
        HourlyForecast("13:00", WeatherCondition.HeavyRain, 20, 24, 74),
    ),
    dailyForecasts = listOf(
        DailyForecast("Sun", WeatherCondition.HeavyRain, 20, 24, 74),
        DailyForecast("Mon", WeatherCondition.Sunny, 20, 24, null),
        DailyForecast("Tue", WeatherCondition.Cloudy, 20, 24, 74),
        DailyForecast("Wed", WeatherCondition.Cloudy, 20, 24, 74),
    ),
)
