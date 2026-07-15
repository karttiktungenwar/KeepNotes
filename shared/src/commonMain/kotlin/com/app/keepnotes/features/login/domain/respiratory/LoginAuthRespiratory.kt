package com.app.keepnotes.features.login.domain.respiratory

import com.app.keepnotes.features.login.domain.model.response.LoginAuthResp
import com.app.keepnotes.core.error.Result

interface LoginAuthRespiratory {
    suspend fun loginAuth(email: String, password: String): Result<LoginAuthResp>

    suspend fun saveAuthToken(token: String)
}