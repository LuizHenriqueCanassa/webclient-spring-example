package br.com.luizcanassa.productapi.service.impl

import br.com.luizcanassa.productapi.domain.request.CreateProductRequest
import br.com.luizcanassa.productapi.domain.response.ProductResponse
import br.com.luizcanassa.productapi.exception.ProductNotFoundException
import br.com.luizcanassa.productapi.mapper.toProduct
import br.com.luizcanassa.productapi.mapper.toProductResponse
import br.com.luizcanassa.productapi.repository.ProductRepository
import br.com.luizcanassa.productapi.service.ProductService
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ProductServiceImpl(
    private val productRepository: ProductRepository
) : ProductService {

    @Transactional
    override fun createProduct(createProductRequest: CreateProductRequest) {
        productRepository.save(createProductRequest.toProduct())
    }

    override fun findAll(): List<ProductResponse> {
        return productRepository.findAll().map {
            it.toProductResponse()
        }
    }

    override fun findById(id: Long): ProductResponse {
        return productRepository.findById(id).orElseThrow {
            throw ProductNotFoundException(message = "ProductId $id not found")
        }.toProductResponse()
    }
}