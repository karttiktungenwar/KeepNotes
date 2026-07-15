package com.app.keepnotes.features.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.keepnotes.core.error.Result
import com.app.keepnotes.features.login.domain.model.request.LoginAuthReq
import com.app.keepnotes.features.login.domain.useCase.LoginAuthUseCase
import com.app.keepnotes.features.login.domain.useCase.SaveAuthTokenUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginAuthViewModel(
    private val loginAuthUseCase: LoginAuthUseCase,
    private val saveAuthTokenUseCase: SaveAuthTokenUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginAuthUiState())
    val uiState: StateFlow<LoginAuthUiState> = _uiState.asStateFlow()

    fun loginAuth(email: String, password: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val request = LoginAuthReq(email = email, password = password)
            when (val result = loginAuthUseCase(request)) {
                is Result.Success -> _uiState.update {
                    it.copy(
                        token = result.data.token,
                        isLoading = false
                    )
                }

                is Result.Error -> _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = result.error.message
                    )
                }
            }
        }
    }

    fun saveAuthToken(token: String) {
        viewModelScope.launch {
            runCatching {
                _uiState.update {
                    it.copy(
                        isLoading = true,
                        token = null,
                        errorMessage = null
                    )
                }
                saveAuthTokenUseCase(token)
            }.onSuccess {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        successMessage = "Login successful",
                        token = null,
                        errorMessage = null
                    )
                }
            }.onFailure { exception ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = exception.message
                    )
                }
            }
        }
    }
}