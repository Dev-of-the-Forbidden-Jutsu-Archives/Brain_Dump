package com.example.apitesting.data.remote

import okhttp3.Interceptor
import okhttp3.Response

//class AuthInterceptor(private val tokenManager: TokenManager) : Interceptor {
//
//    override fun intercept(chain: Interceptor.Chain): Response {
//        // 1. Grab the original request
//        val originalRequest = chain.request()
//
//        // 2. Create a builder so we can modify the request
//        val requestBuilder = originalRequest.newBuilder()
//
//        // 3. Get the token from secure storage
//        val token = tokenManager.getAccessToken()
//
//        // 4. If the token exists, add the Authorization header
//        if (token != null) {
//            requestBuilder.addHeader("Authorization", "Bearer $token")
//        }
//
//        // 5. Build the new request and send it
//        return chain.proceed(requestBuilder.build())
//    }
//}







class AuthInterceptor(
    private val tokenManager: TokenManager
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val originalRequest = chain.request()
        val token = tokenManager.getAccessToken()

        val newRequest = if (token != null) {
            originalRequest.newBuilder()
                .header("Authorization", "Bearer $token")
                .build()
        } else {
            originalRequest
        }

        return chain.proceed(newRequest)
    }
}