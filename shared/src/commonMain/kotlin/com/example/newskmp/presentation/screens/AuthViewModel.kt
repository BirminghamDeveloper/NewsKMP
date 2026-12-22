package com.example.newskmp.presentation.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newskmp.data.remote.entity.AuthState
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class AuthViewModel : ViewModel() {
    private val auth = Firebase.auth
    private val state = MutableStateFlow(AuthState(signedIn = auth.currentUser != null))
    val uiState = state.asStateFlow()

    fun switchMode() {
        val current = state.value
        if (!current.submitting) {
            state.value = current.copy(registering = !current.registering, error = null)
        }
    }

    fun submit(email: String, password: String) {
        val current = state.value
        if (current.submitting || current.signedIn) return
        if (current.registering && password.length < 6) {
            state.value = current.copy(error = "Use at least 6 characters for your password.")
            return
        }
        state.value = current.copy(submitting = true, error = null)
        viewModelScope.launch {
            try {
                if (current.registering) {
                    auth.createUserWithEmailAndPassword(email, password)
                } else {
                    auth.signInWithEmailAndPassword(email, password)
                }
                state.value = AuthState(signedIn = true)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (error: Exception) {
                val message = if (current.registering) {
                    "Couldn’t create your account. Check your details or sign in if you already have an account."
                } else {
                    "Couldn’t sign in. Check your email, password and connection."
                }
                state.value = current.copy(error = message)
            }
        }
    }
}
