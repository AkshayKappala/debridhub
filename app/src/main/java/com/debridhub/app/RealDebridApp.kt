package com.debridhub.app

import android.app.Application
import com.debridhub.app.di.AppContainer

class RealDebridApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
