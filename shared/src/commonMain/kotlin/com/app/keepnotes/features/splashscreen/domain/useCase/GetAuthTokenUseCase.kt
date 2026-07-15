package com.app.keepnotes.features.splashscreen.domain.useCase

import com.app.keepnotes.features.splashscreen.domain.repository.SplashRespiratory

class GetAuthTokenUseCase(private val splashRespiratory: SplashRespiratory) {
    suspend operator fun invoke(): String? {
        return splashRespiratory.getAuthToken()
    }
}