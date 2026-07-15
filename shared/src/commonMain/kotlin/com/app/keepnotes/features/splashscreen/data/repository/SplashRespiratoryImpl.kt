package com.app.keepnotes.features.splashscreen.data.repository

import com.app.keepnotes.core.storage.LocalStorage
import com.app.keepnotes.features.splashscreen.domain.repository.SplashRespiratory

class SplashRespiratoryImpl(
    private val localStorage: LocalStorage
) : SplashRespiratory {
    override suspend fun getAuthToken(): String? {
        return localStorage.getAuthToken()
    }
}