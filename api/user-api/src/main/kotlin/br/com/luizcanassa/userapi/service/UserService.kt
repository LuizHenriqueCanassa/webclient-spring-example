package br.com.luizcanassa.userapi.service

import br.com.luizcanassa.userapi.domain.entity.UserEntity
import br.com.luizcanassa.userapi.domain.request.CreateUserRequest
import br.com.luizcanassa.userapi.domain.response.UserResponse

interface UserService {

    fun createUser(createUserRequest: CreateUserRequest)

    fun findByEmail(email: String): UserResponse
}