package com.example.apitesting.domain.usecase

import com.example.apitesting.domain.model.AuthToken
import com.example.apitesting.domain.repository.AuthRepository
import javax.inject.Inject


class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        username: String,
        password: String
    ): AuthToken {

        return repository.login(username, password)
    }
}

