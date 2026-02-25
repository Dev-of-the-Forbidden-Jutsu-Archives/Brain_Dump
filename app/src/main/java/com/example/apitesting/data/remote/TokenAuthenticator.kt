package com.example.apitesting.data.remote

import okhttp3.Authenticator
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class TokenAuthenticator(
    private val tokenManager: TokenManager
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        // 1. Prevent infinite loops. If the request already failed with a new token, give up.
        if (response.request.header("Authorization") != null && response.priorResponse != null) {
            return null
        }

        // 2. Grab the refresh token from secure storage
        val refreshToken = tokenManager.getRefreshToken() ?: return null

        // 3. Make a SYNCHRONOUS network call to Django to get new tokens
        val newAccessToken = getNewAccessToken(refreshToken)

        // 4. If we successfully got a new token, retry the original request!
        if (newAccessToken != null) {
            return response.request.newBuilder()
                .header("Authorization", "Bearer $newAccessToken")
                .build()
        }

        // 5. If the refresh token was expired/invalid, return null (this forces the user to log out)
        return null
    }

    private fun getNewAccessToken(refreshToken: String): String? {
        // We create a fresh Retrofit instance JUST for refreshing.
        // We do not use the main one, because it has the Interceptor attached and would cause a loop!
        val retrofit = Retrofit.Builder()
            .baseUrl("http://192.168.29.188:8000/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val refreshApi = retrofit.create(RefreshApiService::class.java)

        // .execute() runs synchronously (blocking), which is required inside an Authenticator
        val response = refreshApi.refreshToken(RefreshRequest(refreshToken)).execute()

        if (response.isSuccessful) {
            val newAccess = response.body()?.access
            val newRefresh = response.body()?.refresh

            // Save the brand new tokens back to encrypted storage
            if (newAccess != null && newRefresh != null) {
                tokenManager.saveTokens(newAccess, newRefresh)
                return newAccess
            }
        }

        // If it fails (e.g., refresh token expired), clear the storage
        tokenManager.clearTokens()
        return null
    }
}