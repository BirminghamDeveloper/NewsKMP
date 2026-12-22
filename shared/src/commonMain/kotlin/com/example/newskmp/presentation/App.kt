package com.example.newskmp.presentation

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import com.example.newskmp.domain.AppLanguage
import com.example.newskmp.presentation.settings.LocalAppLanguage
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.newskmp.presentation.navigation.AppNavHost
import com.example.newskmp.presentation.screens.settings.SettingsViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun App() {
    val settingsViewModel = koinViewModel<SettingsViewModel>()
    val savedTheme by settingsViewModel.darkTheme.collectAsStateWithLifecycle(initialValue = null)
    val language by settingsViewModel.language.collectAsStateWithLifecycle(initialValue = AppLanguage.English)
    val direction = if (language == AppLanguage.Arabic) LayoutDirection.Rtl else LayoutDirection.Ltr
    val dark = savedTheme ?: isSystemInDarkTheme()
    val colors = if (dark) darkColorScheme() else lightColorScheme(
        surface = Color(0xFFFFF8EF),
        onSurface = Color(0xFF25211F),
        primary = Color(0xFF963620)
    )
    MaterialTheme(colorScheme = colors) {
        CompositionLocalProvider(LocalAppLanguage provides language, LocalLayoutDirection provides direction) {
            AppNavHost(dark, settingsViewModel::setDarkTheme, settingsViewModel::setLanguage)
        }
    }
}
