package br.com.luizcanassa.userapi.repository

import br.com.luizcanassa.userapi.domain.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {
    fun findByEmail(email: String): User?
}