package com.example.newskmp.domain

interface AuthRepository {
    fun isSignedIn(): Boolean
    suspend fun signIn(email: String, password: String)
    suspend fun createAccount(email: String, password: String)
}
