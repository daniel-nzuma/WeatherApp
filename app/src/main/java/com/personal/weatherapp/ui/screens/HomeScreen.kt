package com.personal.weatherapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.personal.weatherapp.presentation.home.HomeScreenState
import com.personal.weatherapp.ui.components.CurrentWeatherCard
import com.personal.weatherapp.ui.components.DailyForecastSection
import com.personal.weatherapp.ui.components.HourlyForecastSection
import com.personal.weatherapp.ui.model.HomeScreenUi
import com.personal.weatherapp.ui.model.previewHomeScreenUi
import com.personal.weatherapp.ui.theme.WeatherAppTheme
import com.personal.weatherapp.ui.theme.WeatherBackground
import com.personal.weatherapp.ui.theme.WeatherPrimaryBlue

@Composable
fun HomeScreen(
    state: HomeScreenState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = WeatherBackground,
    ) { innerPadding ->
        when (state) {
            HomeScreenState.Loading -> LoadingContent(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )

            is HomeScreenState.Error -> ErrorContent(
                message = state.message,
                onRetry = onRetry,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )

            is HomeScreenState.Success -> HomeContent(
                uiState = state.data,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        }
    }
}

@Composable
private fun HomeContent(
    uiState: HomeScreenUi,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .background(WeatherBackground),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        CurrentWeatherCard(weather = uiState.currentWeather)
        HourlyForecastSection(
            date = uiState.currentWeather.date,
            forecasts = uiState.hourlyForecasts,
        )
        DailyForecastSection(
            title = "Forcats for 7 Days",
            forecasts = uiState.dailyForecasts,
            modifier = Modifier.weight(1f),
        )
    }
}

@Composable
private fun LoadingContent(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        CircularProgressIndicator(color = WeatherPrimaryBlue)
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) {
            Text(text = "Retry")
        }
    }
}

@Preview(showBackground = true, heightDp = 900)
@Composable
private fun HomeScreenPreview() {
    WeatherAppTheme {
        HomeScreen(
            state = HomeScreenState.Success(previewHomeScreenUi),
            onRetry = {},
        )
    }
}
