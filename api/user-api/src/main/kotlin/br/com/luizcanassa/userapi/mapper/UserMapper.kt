package br.com.luizcanassa.userapi.mapper

import br.com.luizcanassa.userapi.domain.entity.UserEntity
import br.com.luizcanassa.userapi.domain.request.CreateUserRequest
import br.com.luizcanassa.userapi.domain.response.UserResponse

fun CreateUserRequest.toUser(password: String?) = UserEntity(
    username = username,
    password = password!!,
    email = email
)

fun UserEntity.toUserResponse() = UserResponse(
    id!!, username, email
)