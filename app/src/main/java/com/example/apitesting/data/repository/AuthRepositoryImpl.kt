package com.example.apitesting.data.repository

import com.example.apitesting.data.model.LoginRequestDto
import com.example.apitesting.data.remote.ApiService
import com.example.apitesting.domain.model.AuthToken
import com.example.apitesting.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: ApiService
) : AuthRepository {

    override suspend fun login(
        username: String,
        password: String
    ): AuthToken {

        val response = api.login(
            LoginRequestDto(username, password)
        )

        return AuthToken(
            accessToken = response.access,
            refreshToken = response.refresh
        )
    }
}