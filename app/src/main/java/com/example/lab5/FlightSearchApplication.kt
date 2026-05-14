package com.example.lab5

import android.app.Application
import com.example.lab5.data.AppContainer
import com.example.lab5.data.DefaultAppContainer

class FlightSearchApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}