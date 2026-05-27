package com.example.wealthsense.data.repository

import com.example.wealthsense.domain.model.User
import com.example.wealthsense.domain.repository.IAuthRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FakeAuthRepository @Inject constructor() : IAuthRepository {
    private val _user = MutableStateFlow<User?>(null)
    
    override fun observeAuthState(): Flow<User?> = _user.asStateFlow()

    override suspend fun login(email: String, password: String): Result<User> {
        delay(1500) // Simulate network delay
        val user = User(id = "123", name = "Test User", email = email)
        _user.value = user
        return Result.success(user)
    }

    override suspend fun register(name: String, email: String, password: String): Result<User> {
        delay(1500)
        val user = User(id = "123", name = name, email = email)
        _user.value = user
        return Result.success(user)
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        delay(1000)
        return Result.success(Unit)
    }

    override suspend fun logout() {
        _user.value = null
    }
}
