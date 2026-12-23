package com.example.newskmp.presentation.screens.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.newskmp.domain.AppLanguage
import com.example.newskmp.presentation.settings.AppText
import com.example.newskmp.presentation.settings.LocalAppLanguage

@Composable
fun SettingsScreen(
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    onLanguageChange: (AppLanguage) -> Unit,
    onBack: () -> Unit
) {
    val language = LocalAppLanguage.current
    Scaffold { padding ->
        Column(Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(20.dp)) {
            TextButton(onClick = onBack) { Text(AppText.Back.inLanguage(language)) }
            Text(AppText.Settings.inLanguage(language), style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(20.dp))
            Row(
                Modifier.fillMaxWidth().toggleable(darkTheme, role = Role.Switch, onValueChange = onThemeChange)
                    .heightIn(min = 56.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(AppText.DarkTheme.inLanguage(language))
                Switch(checked = darkTheme, onCheckedChange = null)
            }
            HorizontalDivider()
            Spacer(Modifier.height(20.dp))
            Text(AppText.Language.inLanguage(language), style = MaterialTheme.typography.titleMedium)
            Column(Modifier.selectableGroup()) {
                AppLanguage.entries.forEach { option ->
                    val selected = language == option
                    Row(
                        Modifier.fillMaxWidth().selectable(selected, role = Role.RadioButton) {
                            onLanguageChange(option)
                        }.heightIn(min = 48.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(selected = selected, onClick = null)
                        Spacer(Modifier.width(12.dp))
                        Text(option.displayName)
                    }
                }
            }
        }
    }
}
