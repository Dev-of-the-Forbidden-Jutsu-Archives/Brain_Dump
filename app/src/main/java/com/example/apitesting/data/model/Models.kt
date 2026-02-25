package com.example.apitesting.data.model

data class LoginRequestDto(
    val username: String,
    val password: String
)

data class LoginResponseDto(
    val access: String,
    val refresh: String
)



