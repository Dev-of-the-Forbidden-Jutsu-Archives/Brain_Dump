package com.example.apitesting.data.remote

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

data class RefreshRequest(val refresh: String)
data class RefreshResponse(val access: String, val refresh: String)

interface RefreshApiService {
    // Note: We return Call<> instead of using "suspend" because we need
    // to run this synchronously using .execute() in the Authenticator
    @POST("token/refresh/")
    fun refreshToken(@Body request: RefreshRequest): Call<RefreshResponse>
}