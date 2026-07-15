package com.app.keepnotes.features.login.data.dto.response

import kotlinx.serialization.Serializable

@Serializable
data class LoginAuthRespDto(
    val token: String
)