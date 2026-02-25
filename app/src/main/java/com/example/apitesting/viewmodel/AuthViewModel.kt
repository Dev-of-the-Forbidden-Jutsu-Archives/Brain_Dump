package com.example.apitesting.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apitesting.data.remote.TokenManager
import com.example.apitesting.domain.model.AuthToken
import com.example.apitesting.domain.usecase.LoginUseCase
import com.example.apitesting.utils.UiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

//import android.util.Log
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.apitesting.data.repository.AuthRepositoryImpl
//import com.example.apitesting.domain.usecase.LoginUseCase
//import dagger.hilt.android.lifecycle.HiltViewModel
//import kotlinx.coroutines.flow.MutableStateFlow
//import kotlinx.coroutines.flow.asStateFlow
//import kotlinx.coroutines.launch
//import javax.inject.Inject
//
//@HiltViewModel
//class AuthViewModel @Inject constructor(
//
//) : ViewModel() {
//
//    private val api = RetrofitClient.api
//    private val repository = AuthRepositoryImpl(api)
//    private val loginUseCase = LoginUseCase(repository)
//
//    private val _state = MutableStateFlow("")
//    val state = _state.asStateFlow()
//
//    fun login(username: String, password: String) {
//        viewModelScope.launch {
//            try {
//                val token = loginUseCase(username, password)
//                _state.value = token.accessToken
//                Log.d("token",token.accessToken)
//            } catch (e: Exception) {
//                _state.value = "Login Failed"
//            }
//        }
//    }
//}



@HiltViewModel
class AuthViewModel @Inject constructor(
    private val tokenManager: TokenManager,
    private val loginUseCase: LoginUseCase
) : ViewModel() {

    private val _loginState = MutableStateFlow<UiState<AuthToken>>(UiState.Idle)
    val loginState: StateFlow<UiState<AuthToken>> = _loginState

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = UiState.Loading

            try {
                val result = loginUseCase(username, password)
                Log.d("auth", result.toString() )
                tokenManager.saveTokens(result.accessToken, result.refreshToken)

                _loginState.value = UiState.Success(result)
            } catch (e: Exception) {
                _loginState.value =
                    UiState.Error(e.message ?: "Something went wrong")
            }
        }
    }
}