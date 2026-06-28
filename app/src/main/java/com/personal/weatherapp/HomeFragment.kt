package com.personal.weatherapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.personal.weatherapp.ui.screens.HomeScreen
import com.personal.weatherapp.ui.theme.WeatherAppTheme

class HomeFragment : Fragment() {

    private val viewModel: com.personal.weatherapp.presentation.home.HomeViewModel by viewModels {
        (requireActivity().application as WeatherApp).container.homeViewModelFactory
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed)
            setContent {
                WeatherAppTheme {
                    val state by viewModel.uiState.collectAsStateWithLifecycle()
                    HomeScreen(
                        state = state,
                        onRetry = viewModel::loadWeather,
                    )
                }
            }
        }
    }
}
