package com.example.newskmp.data.di

import com.example.newskmp.data.local.SettingsDataStoreFactory
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun initKoin(settingsDataStoreFactory: SettingsDataStoreFactory) {
    val storageModule = module {
        single { settingsDataStoreFactory.create() }
    }
    startKoin {
        modules(storageModule, appModule)
    }
}
