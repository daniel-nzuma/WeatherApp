package com.personal.weatherapp.data.mapper

import com.personal.weatherapp.data.remote.dto.CurrentWeatherDataDto
import com.personal.weatherapp.data.remote.dto.DailyWeatherDataDto
import com.personal.weatherapp.data.remote.dto.HourlyWeatherDataDto
import com.personal.weatherapp.data.remote.dto.WeatherDescriptionDto
import com.personal.weatherapp.domain.model.CurrentWeather
import com.personal.weatherapp.domain.model.DailyWeather
import com.personal.weatherapp.domain.model.HomeWeather
import com.personal.weatherapp.domain.model.HourlyWeather
import com.personal.weatherapp.domain.model.WeatherCondition
import com.personal.weatherapp.domain.model.WeatherMetrics
import kotlin.math.roundToInt

object WeatherDtoMapper {

    fun toHomeWeather(
        cityName: String,
        timezone: String,
        current: CurrentWeatherDataDto,
        hourly: List<HourlyWeatherDataDto>,
        daily: List<DailyWeatherDataDto>,
    ): HomeWeather {
        val rainChance = hourly.firstOrNull()?.pop?.toRainChancePercent() ?: 0
        return HomeWeather(
            current = toCurrentWeather(cityName, timezone, current, rainChance),
            hourly = hourly.take(HOURLY_LIMIT).map(::toHourlyWeather),
            daily = daily.take(DAILY_LIMIT).map(::toDailyWeather),
        )
    }

    private fun toCurrentWeather(
        cityName: String,
        timezone: String,
        dto: CurrentWeatherDataDto,
        rainChancePercent: Int,
    ): CurrentWeather {
        val weather = dto.weather.first()
        return CurrentWeather(
            cityName = cityName,
            epochSeconds = dto.dt,
            timezone = timezone,
            temperatureC = dto.temp,
            condition = mapCondition(weather),
            conditionDescription = weather.description.replaceFirstChar { it.uppercase() },
            metrics = WeatherMetrics(
                windSpeedKmh = dto.windSpeed * MPS_TO_KMH,
                rainChancePercent = rainChancePercent,
                pressureMbar = dto.pressure,
                humidityPercent = dto.humidity,
            ),
        )
    }

    private fun toHourlyWeather(dto: HourlyWeatherDataDto): HourlyWeather {
        val weather = dto.weather.first()
        return HourlyWeather(
            epochSeconds = dto.dt,
            condition = mapCondition(weather),
            temperatureC = dto.temp,
            feelsLikeC = dto.feelsLike,
            rainChancePercent = dto.pop.toRainChancePercent(),
        )
    }

    private fun toDailyWeather(dto: DailyWeatherDataDto): DailyWeather {
        val weather = dto.weather.first()
        val rainChance = dto.pop.toRainChancePercent()
        return DailyWeather(
            epochSeconds = dto.dt,
            condition = mapCondition(weather),
            tempMinC = dto.temp.min,
            tempMaxC = dto.temp.max,
            rainChancePercent = rainChance.takeIf { it > 0 },
        )
    }

    private fun mapCondition(weather: WeatherDescriptionDto): WeatherCondition {
        return when {
            weather.id in HEAVY_RAIN_IDS -> WeatherCondition.HeavyRain
            weather.main.equals("Rain", ignoreCase = true) ||
                weather.main.equals("Drizzle", ignoreCase = true) ||
                weather.main.equals("Thunderstorm", ignoreCase = true) -> WeatherCondition.Rain
            weather.main.equals("Clear", ignoreCase = true) -> WeatherCondition.Sunny
            weather.id == 801 -> WeatherCondition.PartlyCloudy
            weather.main.equals("Clouds", ignoreCase = true) -> WeatherCondition.Cloudy
            else -> WeatherCondition.Cloudy
        }
    }

    private fun Double.toRainChancePercent(): Int = (this * 100).roundToInt()

    private const val MPS_TO_KMH = 3.6
    private const val HOURLY_LIMIT = 5
    private const val DAILY_LIMIT = 7

    private val HEAVY_RAIN_IDS = setOf(
        502, 503, 504, 522, 531,
    )
}
