package com.personal.weatherapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.personal.weatherapp.ui.model.HourlyForecast
import com.personal.weatherapp.ui.theme.WeatherOnBlue

@Composable
fun HourlyForecastItem(
    forecast: HourlyForecast,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = forecast.time,
            style = MaterialTheme.typography.labelMedium,
            color = WeatherOnBlue,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(10.dp))
        WeatherConditionIcon(
            condition = forecast.condition,
            size = 26.dp,
            contentDescription = forecast.time,
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "${forecast.tempLow}°/${forecast.tempHigh}°",
            style = MaterialTheme.typography.labelMedium,
            color = WeatherOnBlue,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = "${forecast.rainChance}% rain",
            style = MaterialTheme.typography.labelSmall,
            color = WeatherOnBlue,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun HourlyForecastSection(
    date: String,
    forecasts: List<HourlyForecast>,
    modifier: Modifier = Modifier,
) {
    BlueSection(modifier = modifier) {
        SectionHeader(title = date, bold = true)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 8.dp, bottom = 16.dp),
        ) {
            forecasts.forEach { forecast ->
                HourlyForecastItem(
                    forecast = forecast,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}
