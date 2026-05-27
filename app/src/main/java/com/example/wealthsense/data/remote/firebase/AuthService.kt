package com.example.wealthsense.data.remote.firebase

import com.example.wealthsense.domain.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthService @Inject constructor(
    private val firebaseAuth: FirebaseAuth
){
    fun observeAuthState(): Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            trySend(auth.currentUser?.toDomainUser())
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    suspend fun login(email: String, password: String): User {
        val result = firebaseAuth
            .signInWithEmailAndPassword(email, password)
            .await()
        return result.user?.toDomainUser()
            ?: throw Exception("Login failed. Please try again.")
    }

    suspend fun register(name: String, email: String, password: String): User {
        val result = firebaseAuth
            .createUserWithEmailAndPassword(email, password)
            .await()

        // Save display name to Firebase profile
        result.user?.updateProfile(
            userProfileChangeRequest { displayName = name }
        )?.await()

        return result.user?.toDomainUser()
            ?: throw Exception("Registration failed. Please try again.")
    }

    suspend fun resetPassword(email: String) {
        firebaseAuth.sendPasswordResetEmail(email).await()
    }

    fun logout() {
        firebaseAuth.signOut()
    }

    // Extension — FirebaseUser → domain User
    private fun FirebaseUser.toDomainUser() = User(
        id    = uid,
        name  = displayName ?: "User",
        email = email ?: ""
    )
}