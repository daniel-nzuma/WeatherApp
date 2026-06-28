package com.personal.weatherapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.personal.weatherapp.ui.model.DailyForecast
import com.personal.weatherapp.ui.theme.WeatherOnBlue
import com.personal.weatherapp.ui.theme.WeatherPrimaryBlue

@Composable
fun DailyForecastItem(
    forecast: DailyForecast,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = forecast.day,
            modifier = Modifier.width(52.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = WeatherOnBlue,
        )
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center,
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                WeatherConditionIcon(
                    condition = forecast.condition,
                    size = 22.dp,
                    contentDescription = forecast.day,
                )
                if (forecast.rainChance != null) {
                    Text(
                        text = "${forecast.rainChance}% rain",
                        modifier = Modifier.padding(start = 10.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = WeatherOnBlue,
                    )
                }
            }
        }
        Text(
            text = "${forecast.tempLow}°/${forecast.tempHigh}°",
            style = MaterialTheme.typography.bodyMedium,
            color = WeatherOnBlue,
            textAlign = TextAlign.End,
        )
    }
}

@Composable
fun DailyForecastSection(
    title: String,
    forecasts: List<DailyForecast>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(WeatherPrimaryBlue),
    ) {
        SectionHeader(title = title, bold = false)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
        ) {
            forecasts.forEach { forecast ->
                DailyForecastItem(forecast = forecast)
            }
        }
    }
}
