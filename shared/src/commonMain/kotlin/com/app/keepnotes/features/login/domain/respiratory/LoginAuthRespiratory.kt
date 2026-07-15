package com.app.keepnotes.features.login.domain.respiratory

import com.app.keepnotes.features.login.domain.model.response.LoginAuthResp
import com.app.keepnotes.core.error.Result
import com.app.keepnotes.features.login.domain.model.request.LoginAuthReq

interface LoginAuthRespiratory {
    suspend fun loginAuth(request: LoginAuthReq): Result<LoginAuthResp>

    suspend fun saveAuthToken(token: String)
}