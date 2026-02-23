package br.com.luizcanassa.productapi.domain.response

import java.math.BigDecimal

data class ProductResponse(
    val id: Long,
    val name: String,
    val price: BigDecimal,
    val description: String,
)