package com.personal.weatherapp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.personal.weatherapp.ui.theme.WeatherDotInactive
import com.personal.weatherapp.ui.theme.WeatherOnBlue

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    bold: Boolean = true,
) {
    Text(
        text = title,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 14.dp),
        style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = if (bold) FontWeight.SemiBold else FontWeight.Normal,
        ),
        color = WeatherOnBlue,
    )
}

@Composable
fun PageIndicatorDots(
    pageCount: Int,
    currentPage: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        repeat(pageCount) { index ->
            if (index == currentPage) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(WeatherOnBlue),
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(7.dp)
                        .border(width = 1.5.dp, color = WeatherDotInactive, shape = CircleShape),
                )
            }
        }
    }
}
