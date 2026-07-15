package com.app.keepnotes.features.login.data.dto.request

import kotlinx.serialization.Serializable

@Serializable
data class LoginAuthReqDto(
    val email: String,
    val password: String
)
