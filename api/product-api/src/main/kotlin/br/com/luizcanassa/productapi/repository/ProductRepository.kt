package br.com.luizcanassa.productapi.repository

import br.com.luizcanassa.productapi.domain.entity.Product
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional

interface ProductRepository : JpaRepository<Product, Long> {
}