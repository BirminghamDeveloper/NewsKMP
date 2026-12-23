package com.example.newskmp.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import platform.Foundation.NSHomeDirectory

actual class SettingsDataStoreFactory {
    actual fun create(): DataStore<Preferences> = createSettingsDataStore(NSHomeDirectory() + "/Library")
}
