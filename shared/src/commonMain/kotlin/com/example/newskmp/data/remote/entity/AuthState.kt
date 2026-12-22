package com.example.newskmp.data.remote.entity

data class AuthState(
    val signedIn: Boolean,
    val registering: Boolean = false,
    val submitting: Boolean = false,
    val error: String? = null
)