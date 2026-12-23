package com.example.newskmp.presentation.navigation

import com.example.newskmp.domain.AppLanguage
import com.example.newskmp.presentation.screens.settings.SettingsScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.newskmp.presentation.screens.home.HomeScreen
import com.example.newskmp.presentation.screens.login.AuthViewModel
import com.example.newskmp.presentation.screens.login.LoginScreen
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AppNavHost(
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    onLanguageChange: (AppLanguage) -> Unit
) {
    val navController = rememberNavController()
    val authViewModel = koinViewModel<AuthViewModel>()
    val authState by authViewModel.uiState.collectAsStateWithLifecycle()
    val startRoute = remember {
        if (authState.signedIn) AppRoute.Home else AppRoute.Login
    }

    NavHost(navController = navController, startDestination = startRoute) {
        composable<AppRoute.Login> {
            if (authState.signedIn) {
                LaunchedEffect(Unit) {
                    navController.navigate(AppRoute.Home) {
                        popUpTo<AppRoute.Login> { inclusive = true }
                        launchSingleTop = true
                    }
                }
            } else {
                key(authState.registering) {
                    LoginScreen(
                        onSubmit = authViewModel::submit,
                        onSwitchMode = authViewModel::switchMode,
                        registering = authState.registering,
                        isSubmitting = authState.submitting,
                        errorMessage = authState.error
                    )
                }
            }
        }
        composable<AppRoute.Home> {
            if (authState.signedIn) {
                HomeScreen(onOpenSettings = {
                    navController.navigate(AppRoute.Settings) { launchSingleTop = true }
                })
            } else {
                // A restored Home destination requires a current session.
                LaunchedEffect(Unit) {
                    navController.navigate(AppRoute.Login) {
                        popUpTo<AppRoute.Home> { inclusive = true }
                        launchSingleTop = true
                    }
                }
            }
        }
        composable<AppRoute.Settings> {
            if (authState.signedIn) {
                SettingsScreen(darkTheme, onThemeChange, onLanguageChange, onBack = { navController.popBackStack() })
            } else {
                LaunchedEffect(Unit) {
                    navController.navigate(AppRoute.Login) {
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            }
        }
    }
}
