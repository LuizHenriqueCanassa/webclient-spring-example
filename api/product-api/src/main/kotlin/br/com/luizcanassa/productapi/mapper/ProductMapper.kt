package br.com.luizcanassa.productapi.mapper

import br.com.luizcanassa.productapi.domain.entity.Product
import br.com.luizcanassa.productapi.domain.request.CreateProductRequest
import br.com.luizcanassa.productapi.domain.response.ProductResponse

fun CreateProductRequest.toProduct() = Product(
    name = name,
    description = description,
    price = price
)

fun Product.toProductResponse() = ProductResponse(
    id = id!!,
    name = name,
    description = description,
    price = price
)