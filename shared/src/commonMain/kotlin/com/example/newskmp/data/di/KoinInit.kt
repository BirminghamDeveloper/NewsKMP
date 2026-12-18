package com.example.newskmp.data.di

import com.example.newskmp.data.di.appModule
import org.koin.core.context.startKoin

fun initKoin(){
    startKoin {
        modules(appModule)
    }
}