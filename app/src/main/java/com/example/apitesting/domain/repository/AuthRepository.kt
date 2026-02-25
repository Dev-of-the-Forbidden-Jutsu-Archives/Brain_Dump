package com.example.apitesting.domain.repository

import com.example.apitesting.domain.model.AuthToken

interface AuthRepository {

    suspend fun login(
        username: String,
        password: String
    ): AuthToken


}