package com.example.wealthsense.di

import com.example.wealthsense.data.repository.AuthRepositoryImpl
import com.example.wealthsense.data.repository.FakeAuthRepository
import com.example.wealthsense.domain.repository.IAuthRepository
import com.google.firebase.auth.FirebaseAuth
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object FirebaseModule {

    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth = FirebaseAuth.getInstance()
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        // Switch to FakeAuthRepository for UI testing without real Firebase config
        impl: FakeAuthRepository
        // impl: AuthRepositoryImpl // Uncomment this when real google-services.json is added
    ): IAuthRepository
}