package com.example.newskmp.data.repos

import com.example.newskmp.data.remote.AuthRemoteDataSource
import com.example.newskmp.domain.AuthRepository

class AuthRepositoryImpl(private val remote: AuthRemoteDataSource) : AuthRepository {
    override fun isSignedIn(): Boolean = remote.isSignedIn()

    override suspend fun signIn(email: String, password: String) {
        remote.signIn(email, password)
    }

    override suspend fun createAccount(email: String, password: String) {
        remote.createAccount(email, password)
    }
}
