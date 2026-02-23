package br.com.luizcanassa.userapi.mapper

import br.com.luizcanassa.userapi.domain.entity.User
import br.com.luizcanassa.userapi.domain.request.CreateUserRequest
import br.com.luizcanassa.userapi.domain.response.UserResponse

fun CreateUserRequest.toUser(password: String?) = User(
    username = username,
    password = password!!,
    email = email
)

fun User.toUserResponse() = UserResponse(
    id!!, username, email
)