package com.example.newskmp.data.di

import com.example.newskmp.data.remote.AuthRemoteDataSource
import com.example.newskmp.data.repos.AuthRepositoryImpl
import com.example.newskmp.domain.AuthRepository
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import com.example.newskmp.data.remote.NewsRemoteDataSource
import com.example.newskmp.data.repos.NewsRepositoryImpl
import com.example.newskmp.domain.NewsRepository
import com.example.newskmp.presentation.screens.home.HomeViewModel
import com.example.newskmp.presentation.screens.login.AuthViewModel
import com.example.newskmp.data.local.SettingsLocalDataSource
import com.example.newskmp.data.repos.SettingsRepositoryImpl
import com.example.newskmp.domain.SettingsRepository
import com.example.newskmp.presentation.screens.settings.SettingsViewModel
import io.ktor.client.HttpClient
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    includes(networkModule)

    // Remote data source different style
    single {
        NewsRemoteDataSource(
            client = get<HttpClient>()
        )
    }

    // Repository
    single<NewsRepository> { NewsRepositoryImpl(get()) }

    single { SettingsLocalDataSource(get()) }
    single<SettingsRepository> { SettingsRepositoryImpl(get()) }
    viewModel { SettingsViewModel(get()) }

    // HomeViewModel
    viewModel { HomeViewModel(get()) }
//    viewModelOf(::HomeViewModel)
    single { AuthRemoteDataSource(Firebase.auth) }
    single<AuthRepository> { AuthRepositoryImpl(get()) }
    viewModel { AuthViewModel(get()) }
}