package com.app.keepnotes.features.splashscreen.presentation

data class SplashUiState(
    val token: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
