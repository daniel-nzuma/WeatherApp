package com.personal.weatherapp.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cloud
import androidx.compose.material.icons.outlined.Grain
import androidx.compose.material.icons.outlined.WbCloudy
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.personal.weatherapp.domain.model.WeatherCondition
import com.personal.weatherapp.ui.theme.WeatherOnBlue

fun weatherConditionIcon(condition: WeatherCondition): ImageVector = when (condition) {
    WeatherCondition.HeavyRain -> Icons.Outlined.Grain
    WeatherCondition.Rain -> Icons.Outlined.Grain
    WeatherCondition.PartlyCloudy -> Icons.Outlined.WbCloudy
    WeatherCondition.Sunny -> Icons.Outlined.WbSunny
    WeatherCondition.Cloudy -> Icons.Outlined.Cloud
}

@Composable
fun WeatherConditionIcon(
    condition: WeatherCondition,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
    contentDescription: String? = null,
) {
    Icon(
        imageVector = weatherConditionIcon(condition),
        contentDescription = contentDescription,
        modifier = modifier.size(size),
        tint = WeatherOnBlue,
    )
}
