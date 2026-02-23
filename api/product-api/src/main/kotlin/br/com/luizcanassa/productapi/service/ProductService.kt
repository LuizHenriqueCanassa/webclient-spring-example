package br.com.luizcanassa.productapi.service

import br.com.luizcanassa.productapi.domain.entity.Product
import br.com.luizcanassa.productapi.domain.request.CreateProductRequest
import br.com.luizcanassa.productapi.domain.response.ProductResponse

interface ProductService {
    fun createProduct(createProductRequest: CreateProductRequest)
    fun findAll(): List<ProductResponse>
    fun findById(id: Long): ProductResponse
}