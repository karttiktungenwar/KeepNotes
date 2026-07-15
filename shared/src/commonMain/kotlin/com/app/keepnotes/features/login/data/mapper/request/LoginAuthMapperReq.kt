package com.app.keepnotes.features.login.data.mapper.request

import com.app.keepnotes.features.login.data.dto.request.LoginAuthReqDto

fun LoginAuthReqDto.toDomain() : LoginAuthReqDto = LoginAuthReqDto(
    email = email,
    password = password
)