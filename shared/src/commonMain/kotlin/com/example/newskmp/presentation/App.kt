package com.example.newskmp.presentation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.newskmp.presentation.screens.home.HomeScreen
import com.example.newskmp.presentation.screens.login.LoginScreen

import com.example.newskmp.presentation.screens.login.AuthViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun App() {
    MaterialTheme {
        val viewModel = koinViewModel<AuthViewModel>()
        val state by viewModel.uiState.collectAsStateWithLifecycle()
        if (state.signedIn) {
            HomeScreen()
        } else {
            key(state.registering) {
                LoginScreen(
                    onSubmit = viewModel::submit,
                    onSwitchMode = viewModel::switchMode,
                    registering = state.registering,
                    isSubmitting = state.submitting,
                    errorMessage = state.error
                )
            }
        }
    }
}
