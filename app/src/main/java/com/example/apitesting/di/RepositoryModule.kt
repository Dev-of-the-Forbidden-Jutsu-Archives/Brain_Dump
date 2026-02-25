package com.example.apitesting.di

import com.example.apitesting.data.repository.AuthRepositoryImpl
import com.example.apitesting.data.repository.NotesRepositoryImpl
import com.example.apitesting.domain.repository.AuthRepository
import com.example.apitesting.domain.repository.NotesRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    // Auth Repository
    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository

    // Notes Repository
    @Binds
    @Singleton
    abstract fun bindNotesRepository(
        impl: NotesRepositoryImpl
    ): NotesRepository


}