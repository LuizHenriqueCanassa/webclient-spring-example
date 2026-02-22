package br.com.luizcanassa.userapi.domain.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class CreateUserRequest(
    @field:NotBlank(message = "Name cannot be blank")
    val username: String,
    @field:NotBlank(message = "Password cannot be blank")
    val password: String,
    @field:NotBlank(message = "Email cannot be blank")
    @field:Email(message = "Must be a valid email address")
    val email: String,
)
