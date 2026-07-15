package com.app.keepnotes.features.login.presentation

import androidx.lifecycle.viewmodel.ViewModelStoreProvider

data class LoginAuthUiState(
    val successMessage: String? =null,
    val token: String? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
