package com.app.keepnotes.features.login.data.repository

import com.app.keepnotes.core.error.AppError
import com.app.keepnotes.core.error.Result
import com.app.keepnotes.core.storage.LocalStorage
import com.app.keepnotes.features.login.data.dataSource.remote.LoginAuthApi
import com.app.keepnotes.features.login.domain.model.request.LoginAuthReq
import com.app.keepnotes.features.login.domain.model.response.LoginAuthResp
import com.app.keepnotes.features.login.domain.respiratory.LoginAuthRespiratory
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.http.HttpStatusCode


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
        localStorage.saveAuthToken(token)
    }

    private inline fun <T> safeApiCall(block: () -> T): Result<T> {
        return try {
            Result.Success(block())
        } catch (exception: ClientRequestException) {
            when (exception.response.status) {
                HttpStatusCode.BadRequest -> Result.Error(AppError.NotFound("User not Found"))
                HttpStatusCode.NotFound -> Result.Error(AppError.NotFound(exception.message))
                else -> Result.Error(AppError.Network(exception.message))
            }
        } catch (exception: ServerResponseException) {
            Result.Error(AppError.Network(exception.message))
        } catch (exception: Exception) {
            Result.Error(AppError.Unknown(exception.message ?: "Unknown error"))
        }
    }

}