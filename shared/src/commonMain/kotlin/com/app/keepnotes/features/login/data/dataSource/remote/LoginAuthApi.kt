package com.app.keepnotes.features.login.data.dataSource.remote

import com.app.keepnotes.features.login.domain.model.request.LoginAuthReq
import com.app.keepnotes.features.login.data.dto.request.LoginAuthReqDto
import com.app.keepnotes.features.login.data.dto.response.LoginAuthRespDto
import com.app.keepnotes.core.network.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class LoginAuthApi  (
    private val httpClient: HttpClient,
) {

    suspend fun loginAuth(request: LoginAuthReq) : LoginAuthRespDto {
        return httpClient.post(ApiConstants.LOGIN) {
            header("x-api-key", ApiConstants.API_KEY)
            contentType(ContentType.Application.Json)
            setBody(
                LoginAuthReqDto(
                    email = request.email,
                    password = request.password
                )
            )
        }.body();
    }

}