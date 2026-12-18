package com.example.newskmp.data.di

import org.koin.dsl.module

val appModule = module {
    includes(networkModule)
}