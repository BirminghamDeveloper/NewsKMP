package com.example.newskmp.domain

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val darkTheme: Flow<Boolean?>
    suspend fun setDarkTheme(enabled: Boolean)

    val language: Flow<AppLanguage>
    suspend fun setLanguage(language: AppLanguage)
}
