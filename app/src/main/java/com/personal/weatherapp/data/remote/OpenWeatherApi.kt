package com.personal.weatherapp.data.remote

import com.personal.weatherapp.data.remote.dto.CurrentWeatherDataDto
import com.personal.weatherapp.data.remote.dto.DailyWeatherDataDto
import com.personal.weatherapp.data.remote.dto.HourlyWeatherDataDto
import com.personal.weatherapp.data.remote.dto.OneCallResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenWeatherApi {

    @GET("data/4.0/onecall/current")
    suspend fun getCurrentWeather(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "en",
        @Query("appid") apiKey: String,
    ): OneCallResponseDto<CurrentWeatherDataDto>

    @GET("data/4.0/onecall/timeline/1h")
    suspend fun getHourlyForecast(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "en",
        @Query("appid") apiKey: String,
    ): OneCallResponseDto<HourlyWeatherDataDto>

    @GET("data/4.0/onecall/timeline/1day")
    suspend fun getDailyForecast(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("units") units: String = "metric",
        @Query("lang") lang: String = "en",
        @Query("appid") apiKey: String,
    ): OneCallResponseDto<DailyWeatherDataDto>
}
