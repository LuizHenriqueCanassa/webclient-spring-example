package br.com.luizcanassa.productapi.domain.request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PositiveOrZero
import java.math.BigDecimal

data class CreateProductRequest(
    @field:NotBlank(message = "Product name must not be empty")
    val name: String,
    @field:NotBlank(message = "Product description must not be empty")
    val description: String,
    @field:PositiveOrZero(message = "Product price must be positive")
    val price: BigDecimal,
)
