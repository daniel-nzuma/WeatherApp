package com.personal.weatherapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.personal.weatherapp.core.location.DefaultLocation
import com.personal.weatherapp.domain.usecase.GetHomeWeatherUseCase
import com.personal.weatherapp.presentation.mapper.WeatherUiMapper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getHomeWeatherUseCase: GetHomeWeatherUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeScreenState>(HomeScreenState.Loading)
    val uiState: StateFlow<HomeScreenState> = _uiState.asStateFlow()

    init {
        loadWeather()
    }

    fun loadWeather() {
        viewModelScope.launch {
            _uiState.value = HomeScreenState.Loading
            getHomeWeatherUseCase(
                lat = DefaultLocation.LAT,
                lon = DefaultLocation.LON,
                cityName = DefaultLocation.CITY_NAME,
            ).fold(
                onSuccess = { weather ->
                    _uiState.value = HomeScreenState.Success(
                        WeatherUiMapper.toHomeScreenUi(weather),
                    )
                },
                onFailure = { error ->
                    _uiState.value = HomeScreenState.Error(
                        error.message ?: "Failed to load weather",
                    )
                },
            )
        }
    }
}

class HomeViewModelFactory(
    private val getHomeWeatherUseCase: GetHomeWeatherUseCase,
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            return HomeViewModel(getHomeWeatherUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
