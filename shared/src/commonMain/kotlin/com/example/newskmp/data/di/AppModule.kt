package com.example.newskmp.data.di

import com.example.newskmp.data.remote.NewsRemoteDataSource
import com.example.newskmp.data.remote.NewsRepositoryImpl
import com.example.newskmp.domain.NewsRepository
import org.koin.dsl.module

val appModule = module {
    includes(networkModule)

    // Remote data source
    single {
        NewsRemoteDataSource(get())
    }

    // Repository
    single<NewsRepository> { NewsRepositoryImpl(get()) }
}