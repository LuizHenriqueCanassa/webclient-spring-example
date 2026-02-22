package br.com.luizcanassa.userapi.service.impl

import br.com.luizcanassa.userapi.domain.request.CreateUserRequest
import br.com.luizcanassa.userapi.domain.response.UserResponse
import br.com.luizcanassa.userapi.exception.UserNotFoundException
import br.com.luizcanassa.userapi.mapper.toUser
import br.com.luizcanassa.userapi.mapper.toUserResponse
import br.com.luizcanassa.userapi.repository.UserRepository
import br.com.luizcanassa.userapi.service.UserService
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserServiceImpl(
    private val userRepository: UserRepository,
    private val passwordEncoder: BCryptPasswordEncoder
) : UserService {

    override fun createUser(createUserRequest: CreateUserRequest) {
        userRepository.save(createUserRequest.toUser(passwordEncoder.encode(createUserRequest.password)))
    }

    override fun findByEmail(email: String): UserResponse {
        val user = userRepository.findByEmail(email) ?: throw UserNotFoundException("Nenhum usuário encontrado.")

        return user.toUserResponse()
    }

}