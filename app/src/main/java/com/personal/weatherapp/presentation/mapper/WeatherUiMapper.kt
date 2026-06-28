package com.personal.weatherapp.presentation.mapper

import com.personal.weatherapp.domain.model.CurrentWeather
import com.personal.weatherapp.domain.model.DailyWeather
import com.personal.weatherapp.domain.model.HomeWeather
import com.personal.weatherapp.domain.model.HourlyWeather
import com.personal.weatherapp.ui.model.CurrentWeatherUi
import com.personal.weatherapp.ui.model.DailyForecast
import com.personal.weatherapp.ui.model.HomeScreenUi
import com.personal.weatherapp.ui.model.HourlyForecast
import com.personal.weatherapp.ui.model.WeatherMetric
import com.personal.weatherapp.ui.model.WeatherMetricIcons
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

object WeatherUiMapper {

    private val dateFormatter = DateTimeFormatter.ofPattern("EEEE | MMM d", Locale.ENGLISH)
    private val dayFormatter = DateTimeFormatter.ofPattern("EEE", Locale.ENGLISH)
    private val hourFormatter = DateTimeFormatter.ofPattern("HH:mm")

    fun toHomeScreenUi(homeWeather: HomeWeather): HomeScreenUi {
        val zoneId = ZoneId.of(homeWeather.current.timezone)
        return HomeScreenUi(
            currentWeather = toCurrentWeatherUi(homeWeather.current, zoneId),
            hourlyForecasts = homeWeather.hourly.mapIndexed { index, hourly ->
                toHourlyForecast(hourly, zoneId, isNow = index == 0)
            },
            dailyForecasts = homeWeather.daily.map { toDailyForecast(it, zoneId) },
        )
    }

    private fun toCurrentWeatherUi(current: CurrentWeather, zoneId: ZoneId): CurrentWeatherUi {
        val metrics = current.metrics
        return CurrentWeatherUi(
            city = current.cityName,
            date = formatDate(current.epochSeconds, zoneId),
            temperature = current.temperatureC.roundToInt(),
            condition = current.condition,
            conditionLabel = current.conditionDescription,
            pageCount = 1,
            currentPage = 0,
            metrics = listOf(
                WeatherMetric(
                    icon = WeatherMetricIcons.wind,
                    value = "${formatDecimal(metrics.windSpeedKmh)} km/h",
                    label = "Wind",
                ),
                WeatherMetric(
                    icon = WeatherMetricIcons.rain,
                    value = "${metrics.rainChancePercent}%",
                    label = "Chance of rain",
                ),
                WeatherMetric(
                    icon = WeatherMetricIcons.pressure,
                    value = "${metrics.pressureMbar} mbar",
                    label = "Pressure",
                ),
                WeatherMetric(
                    icon = WeatherMetricIcons.humidity,
                    value = "${metrics.humidityPercent}%",
                    label = "Humidity ${metrics.humidityPercent}%",
                ),
            ),
        )
    }

    private fun toHourlyForecast(
        hourly: HourlyWeather,
        zoneId: ZoneId,
        isNow: Boolean,
    ): HourlyForecast {
        val tempHigh = hourly.temperatureC.roundToInt()
        val tempLow = hourly.feelsLikeC.roundToInt().coerceAtMost(tempHigh)
        return HourlyForecast(
            time = if (isNow) "Now" else formatHour(hourly.epochSeconds, zoneId),
            condition = hourly.condition,
            tempLow = tempLow,
            tempHigh = tempHigh,
            rainChance = hourly.rainChancePercent,
        )
    }

    private fun toDailyForecast(daily: DailyWeather, zoneId: ZoneId): DailyForecast {
        return DailyForecast(
            day = formatDay(daily.epochSeconds, zoneId),
            condition = daily.condition,
            tempLow = daily.tempMinC.roundToInt(),
            tempHigh = daily.tempMaxC.roundToInt(),
            rainChance = daily.rainChancePercent,
        )
    }

    private fun formatDate(epochSeconds: Long, zoneId: ZoneId): String {
        return Instant.ofEpochSecond(epochSeconds)
            .atZone(zoneId)
            .format(dateFormatter)
    }

    private fun formatHour(epochSeconds: Long, zoneId: ZoneId): String {
        return Instant.ofEpochSecond(epochSeconds)
            .atZone(zoneId)
            .format(hourFormatter)
    }

    private fun formatDay(epochSeconds: Long, zoneId: ZoneId): String {
        return Instant.ofEpochSecond(epochSeconds)
            .atZone(zoneId)
            .format(dayFormatter)
    }

    private fun formatDecimal(value: Double): String {
        return if (value % 1.0 == 0.0) {
            value.roundToInt().toString()
        } else {
            String.format(Locale.US, "%.1f", value)
        }
    }
}
