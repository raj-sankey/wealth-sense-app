package com.example.wealthsense.data.repository

import com.example.wealthsense.data.remote.firebase.AuthService
import com.example.wealthsense.domain.model.User
import com.example.wealthsense.domain.repository.IAuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService
) : IAuthRepository {

    override fun observeAuthState(): Flow<User?> =
        authService.observeAuthState()

    override suspend fun login(email: String, password: String): Result<User> =
        runCatching { authService.login(email, password) }

    override suspend fun register(name: String, email: String, password: String): Result<User> =
        runCatching { authService.register(name, email, password) }

    override suspend fun resetPassword(email: String): Result<Unit> =
        runCatching { authService.resetPassword(email) }

    override suspend fun logout() =
        authService.logout()
}