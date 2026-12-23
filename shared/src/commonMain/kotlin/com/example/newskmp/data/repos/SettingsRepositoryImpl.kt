package com.example.newskmp.data.repos

import com.example.newskmp.domain.AppLanguage
import com.example.newskmp.data.local.SettingsLocalDataSource
import com.example.newskmp.domain.SettingsRepository
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl(private val localDataSource: SettingsLocalDataSource) : SettingsRepository {
    override val darkTheme: Flow<Boolean?> = localDataSource.darkTheme

    override suspend fun setDarkTheme(enabled: Boolean) {
        localDataSource.setDarkTheme(enabled)
    }

    override val language = localDataSource.language

    override suspend fun setLanguage(language: AppLanguage) {
        localDataSource.setLanguage(language)
    }
}
