package com.learning.composepokedexapp

import android.app.Application
import com.learning.composepokedexapp.data.di.AppModule
import com.learning.composepokedexapp.data.di.DefaultAppModule
import timber.log.Timber

class ComposePokedexApplication :  Application() {

    lateinit var appModule : DefaultAppModule
    override fun onCreate() {
        super.onCreate()
        appModule = AppModule()
        Timber.plant(Timber.DebugTree())
    }
}