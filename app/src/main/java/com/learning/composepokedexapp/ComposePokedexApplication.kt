package com.learning.composepokedexapp

import android.app.Application
import timber.log.Timber

class ComposePokedexApplication :  Application() {

    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
    }
}