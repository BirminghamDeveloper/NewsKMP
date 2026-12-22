package com.example.newskmp

import android.app.Application
import com.example.newskmp.data.local.SettingsDataStoreFactory
import com.example.newskmp.data.di.initKoin

class NewsApplication : Application(){
    override fun onCreate() {
        super.onCreate()

        // Initialise Koin when the application starts
        initKoin(SettingsDataStoreFactory(this))
    }
}
