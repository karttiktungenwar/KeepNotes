package com.app.keepnotes.features.login.data.repository

import com.app.keepnotes.core.error.Result
import com.app.keepnotes.core.error.safeApiCall
import com.app.keepnotes.core.error.safeStorageCall
import com.app.keepnotes.core.storage.LocalStorage
import com.app.keepnotes.features.login.data.dataSource.remote.LoginAuthApi
import com.app.keepnotes.features.login.domain.model.request.LoginAuthReq
import com.app.keepnotes.features.login.domain.model.response.LoginAuthResp
import com.app.keepnotes.features.login.domain.respiratory.LoginAuthRespiratory


class LoginAuthRespiratoryImpl(
    private val loginAuthApi: LoginAuthApi,
    private val localStorage: LocalStorage
) : LoginAuthRespiratory {
    override suspend fun loginAuth(
        request: LoginAuthReq
    ): Result<LoginAuthResp> {
        return safeApiCall {
            val response = loginAuthApi.loginAuth(request);
            LoginAuthResp(response.token);
        }
    }

    override suspend fun saveAuthToken(token: String) {
        safeStorageCall {
            localStorage.saveAuthToken(token)
        }
    }
}
