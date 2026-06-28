package com.personal.weatherapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val WeatherColorScheme = lightColorScheme(
    primary = WeatherPrimaryBlue,
    onPrimary = WeatherOnBlue,
    background = WeatherBackground,
    onBackground = WeatherPrimaryBlue,
    surface = WeatherPrimaryBlue,
    onSurface = WeatherOnBlue,
)

@Composable
fun WeatherAppTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = WeatherColorScheme,
        typography = Typography,
        content = content,
    )
}
