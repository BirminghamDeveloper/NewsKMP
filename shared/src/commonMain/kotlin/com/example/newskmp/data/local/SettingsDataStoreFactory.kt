package com.example.newskmp.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import okio.Path.Companion.toPath

expect class SettingsDataStoreFactory {
    fun create(): DataStore<Preferences>
}

internal fun createSettingsDataStore(directory: String): DataStore<Preferences> =
    PreferenceDataStoreFactory.createWithPath {
        directory.toPath() / "theme.preferences_pb"
    }
