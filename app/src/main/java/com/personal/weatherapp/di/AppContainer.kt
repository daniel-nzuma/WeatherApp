package com.personal.weatherapp.di

import com.personal.weatherapp.BuildConfig
import com.personal.weatherapp.data.remote.OpenWeatherApi
import com.personal.weatherapp.data.repository.WeatherRepositoryImpl
import com.personal.weatherapp.domain.repository.WeatherRepository
import com.personal.weatherapp.domain.usecase.GetHomeWeatherUseCase
import com.personal.weatherapp.presentation.home.HomeViewModelFactory
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BASIC
                },
            )
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val openWeatherApi: OpenWeatherApi by lazy {
        retrofit.create(OpenWeatherApi::class.java)
    }

    private val weatherRepository: WeatherRepository by lazy {
        WeatherRepositoryImpl(
            api = openWeatherApi,
            apiKey = BuildConfig.OPENWEATHER_API_KEY,
        )
    }

    private val getHomeWeatherUseCase: GetHomeWeatherUseCase by lazy {
        GetHomeWeatherUseCase(weatherRepository)
    }

    val homeViewModelFactory: HomeViewModelFactory by lazy {
        HomeViewModelFactory(getHomeWeatherUseCase)
    }

    private companion object {
        const val BASE_URL = "https://api.openweathermap.org/"
    }
}
