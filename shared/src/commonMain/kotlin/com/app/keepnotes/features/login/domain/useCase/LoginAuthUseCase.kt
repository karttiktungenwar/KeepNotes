package com.app.keepnotes.features.login.domain.useCase

import com.app.keepnotes.core.error.Result
import com.app.keepnotes.features.login.domain.model.request.LoginAuthReq
import com.app.keepnotes.features.login.domain.model.response.LoginAuthResp
import com.app.keepnotes.features.login.domain.respiratory.LoginAuthRespiratory

class LoginAuthUseCase (
    private val repository: LoginAuthRespiratory,
) {
    suspend operator fun invoke(request: LoginAuthReq): Result<LoginAuthResp> {
        return repository.loginAuth(request);
    }
}