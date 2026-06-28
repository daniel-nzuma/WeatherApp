package com.personal.weatherapp

import android.app.Application
import com.personal.weatherapp.di.AppContainer

class WeatherApp : Application() {

    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer()
    }
}
