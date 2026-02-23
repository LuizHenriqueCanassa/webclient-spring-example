package br.com.luizcanassa.productapi.controller

import br.com.luizcanassa.productapi.domain.request.CreateProductRequest
import br.com.luizcanassa.productapi.service.ProductService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class ProductController(
    val productService: ProductService
) {

    @PostMapping("/products")
    fun createProduct(@RequestBody @Valid createProductRequest: CreateProductRequest) = productService.createProduct(createProductRequest)

    @GetMapping("/products")
    fun findAll() = productService.findAll()

    @GetMapping("/products/{id}")
    fun findById(@PathVariable id: Long) = productService.findById(id)
}