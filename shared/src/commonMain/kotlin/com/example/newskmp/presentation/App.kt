package com.example.newskmp.presentation

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import com.example.newskmp.presentation.screens.home.HomeScreen
import com.example.newskmp.presentation.screens.login.LoginScreen

@Composable
@Preview
fun App() {
    MaterialTheme {
        LoginScreen(
            onSignIn = {_, _ ->
                // Connect to Firebase Authentication in the next step.
            },
            onCreateAccount = {
                // Open the registration screen once navigation is ready.
            }
        )
    }
}
