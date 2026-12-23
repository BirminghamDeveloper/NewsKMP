package com.example.newskmp.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import android.content.Context

actual class SettingsDataStoreFactory(context: Context) {
    private val directory = context.applicationContext.filesDir.absolutePath

    actual fun create(): DataStore<Preferences> = createSettingsDataStore(directory)
}
