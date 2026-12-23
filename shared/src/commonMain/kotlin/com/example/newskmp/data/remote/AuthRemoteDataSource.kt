package com.example.newskmp.data.remote

import dev.gitlive.firebase.auth.FirebaseAuth

class AuthRemoteDataSource(private val firebaseAuth: FirebaseAuth) {
    fun isSignedIn(): Boolean = firebaseAuth.currentUser != null

    suspend fun signIn(email: String, password: String) {
        firebaseAuth.signInWithEmailAndPassword(email, password)
    }

    suspend fun createAccount(email: String, password: String) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
    }
}
