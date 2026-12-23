package com.example.newskmp.data.local

import com.example.newskmp.domain.AppLanguage
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.map

class SettingsLocalDataSource(private val store: DataStore<Preferences>) {
    private val darkThemeKey = booleanPreferencesKey("dark_theme")

    // A missing preference lets the app follow the device theme.
    val darkTheme = store.data.map { preferences -> preferences[darkThemeKey] }

    suspend fun setDarkTheme(enabled: Boolean) {
        store.edit { preferences -> preferences[darkThemeKey] = enabled }
    }

    private val languageKey = stringPreferencesKey("app_language")

    val language = store.data.map { preferences ->
        AppLanguage.entries.firstOrNull { it.code == preferences[languageKey] } ?: AppLanguage.English
    }

    suspend fun setLanguage(language: AppLanguage) {
        store.edit { it[languageKey] = language.code }
    }
}
