package com.app.keepnotes.features.login.data.mapper.response

import com.app.keepnotes.features.login.data.dto.response.LoginAuthRespDto

fun LoginAuthRespDto.toDomain() : LoginAuthRespDto = LoginAuthRespDto(
    token = token
)