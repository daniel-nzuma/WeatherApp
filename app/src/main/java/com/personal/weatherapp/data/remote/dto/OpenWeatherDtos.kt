package com.personal.weatherapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class WeatherDescriptionDto(
    val id: Int,
    val main: String,
    val description: String,
    val icon: String,
)

data class OneCallResponseDto<T>(
    val lat: Double,
    val lon: Double,
    val timezone: String,
    @SerializedName("timezone_offset") val timezoneOffset: Int,
    val data: List<T>,
)

data class CurrentWeatherDataDto(
    val dt: Long,
    val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    val pressure: Int,
    val humidity: Int,
    @SerializedName("wind_speed") val windSpeed: Double,
    @SerializedName("wind_deg") val windDeg: Int,
    val clouds: Int,
    val weather: List<WeatherDescriptionDto>,
)

data class HourlyWeatherDataDto(
    val dt: Long,
    val temp: Double,
    @SerializedName("feels_like") val feelsLike: Double,
    val pop: Double,
    val weather: List<WeatherDescriptionDto>,
)

data class DailyTempDto(
    val min: Double,
    val max: Double,
)

data class DailyWeatherDataDto(
    val dt: Long,
    val temp: DailyTempDto,
    val pop: Double,
    val weather: List<WeatherDescriptionDto>,
)
