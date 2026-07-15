package com.app.keepnotes.features.login.domain.useCase

import com.app.keepnotes.features.login.domain.respiratory.LoginAuthRespiratory

class SaveAuthTokenUseCase(private val loginAuthRespiratory: LoginAuthRespiratory) {
    suspend operator fun invoke(token: String) {
        loginAuthRespiratory.saveAuthToken(token)
    }
}