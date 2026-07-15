package com.app.keepnotes.features.splashscreen.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.keepnotes.features.splashscreen.domain.useCase.GetAuthTokenUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SplashViewModel(
    private val getAuthTokenUseCase: GetAuthTokenUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    init {
        getAuthToken()
    }

    fun getAuthToken() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try{
                val token = getAuthTokenUseCase()
                _uiState.update { it.copy(token = token, isLoading = false) }
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = e.message, isLoading = false) }
            }
        }
    }
}