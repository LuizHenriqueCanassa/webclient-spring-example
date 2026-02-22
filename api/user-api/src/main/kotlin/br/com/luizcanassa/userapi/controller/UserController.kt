package br.com.luizcanassa.userapi.controller

import br.com.luizcanassa.userapi.domain.request.CreateUserRequest
import br.com.luizcanassa.userapi.domain.response.UserResponse
import br.com.luizcanassa.userapi.service.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController(
    private val userService: UserService
) {

    @PostMapping("/user")
    fun createUser(@RequestBody @Valid request: CreateUserRequest): ResponseEntity<Void> {
        userService.createUser(request)

        return ResponseEntity.status(HttpStatus.CREATED).build()
    }

    @GetMapping("/user")
    fun findByEmail(@RequestParam("email") email: String): ResponseEntity<UserResponse> {
        return ResponseEntity.ok(userService.findByEmail(email))
    }
}