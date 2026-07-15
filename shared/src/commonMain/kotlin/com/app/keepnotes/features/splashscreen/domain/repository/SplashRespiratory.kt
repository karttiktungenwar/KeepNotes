package com.app.keepnotes.features.splashscreen.domain.repository

interface SplashRespiratory{
    suspend fun getAuthToken(): String?
}

