package com.personal.weatherapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.personal.weatherapp.ui.model.CurrentWeatherUi
import com.personal.weatherapp.ui.theme.WeatherDivider
import com.personal.weatherapp.ui.theme.WeatherGradientEnd
import com.personal.weatherapp.ui.theme.WeatherGradientStart
import com.personal.weatherapp.ui.theme.WeatherOnBlue

private val CardCornerRadius = 36.dp

@Composable
fun CurrentWeatherCard(
    weather: CurrentWeatherUi,
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit = {},
    onMenuClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 20.dp)
            .clip(RoundedCornerShape(CardCornerRadius))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(WeatherGradientStart, WeatherGradientEnd),
                ),
            ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
        ) {
            CurrentWeatherTopBar(
                city = weather.city,
                pageCount = weather.pageCount,
                currentPage = weather.currentPage,
                onAddClick = onAddClick,
                onMenuClick = onMenuClick,
            )
            Text(
                text = weather.date,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp, end = 4.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = WeatherOnBlue,
                textAlign = TextAlign.End,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                WeatherConditionIcon(
                    condition = weather.condition,
                    size = 120.dp,
                    contentDescription = weather.conditionLabel,
                )
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${weather.temperature}°",
                        style = MaterialTheme.typography.displayLarge,
                        color = WeatherOnBlue,
                    )
                    Text(
                        text = weather.conditionLabel,
                        style = MaterialTheme.typography.bodyLarge,
                        color = WeatherOnBlue,
                    )
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 4.dp),
                thickness = 1.dp,
                color = WeatherDivider,
            )
            Spacer(modifier = Modifier.height(20.dp))
            WeatherMetricsGrid(metrics = weather.metrics)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun CurrentWeatherTopBar(
    city: String,
    pageCount: Int,
    currentPage: Int,
    onAddClick: () -> Unit,
    onMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 2.dp),
    ) {
        Icon(
            imageVector = Icons.Outlined.Add,
            contentDescription = "Add city",
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(28.dp)
                .clickable(onClick = onAddClick)
                .padding(2.dp),
            tint = WeatherOnBlue,
        )
        Column(
            modifier = Modifier.align(Alignment.TopCenter),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = city,
                style = MaterialTheme.typography.titleLarge,
                color = WeatherOnBlue,
            )
            Spacer(modifier = Modifier.height(8.dp))
            PageIndicatorDots(
                pageCount = pageCount,
                currentPage = currentPage,
            )
        }
        Icon(
            imageVector = Icons.Outlined.MoreVert,
            contentDescription = "Menu",
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(28.dp)
                .clickable(onClick = onMenuClick)
                .padding(2.dp),
            tint = WeatherOnBlue,
        )
    }
}

@Composable
private fun WeatherMetricsGrid(
    metrics: List<com.personal.weatherapp.ui.model.WeatherMetric>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        metrics.chunked(2).forEach { rowMetrics ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                rowMetrics.forEach { metric ->
                    WeatherMetricItem(
                        icon = metric.icon,
                        value = metric.value,
                        label = metric.label,
                        modifier = Modifier.weight(1f),
                    )
                }
                if (rowMetrics.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
