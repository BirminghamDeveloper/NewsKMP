package com.example.newskmp.data.di

import com.example.newskmp.data.remote.NewsRemoteDataSource
import com.example.newskmp.data.remote.NewsRepositoryImpl
import com.example.newskmp.domain.NewsRepository
import com.example.newskmp.presentation.screens.home.HomeViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    includes(networkModule)

    // Remote data source
    single {
        NewsRemoteDataSource(get())
    }

    // Repository
    single<NewsRepository> { NewsRepositoryImpl(get()) }

    // HomeViewModel
    viewModel { HomeViewModel(get()) }
}