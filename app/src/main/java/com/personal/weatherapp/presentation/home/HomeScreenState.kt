package com.personal.weatherapp.presentation.home

import com.personal.weatherapp.ui.model.HomeScreenUi

sealed interface HomeScreenState {
    data object Loading : HomeScreenState
    data class Success(val data: HomeScreenUi) : HomeScreenState
    data class Error(val message: String) : HomeScreenState
}
