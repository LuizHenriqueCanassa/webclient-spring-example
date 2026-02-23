package br.com.luizcanassa.webclient.client.productapi;

import br.com.luizcanassa.webclient.client.productapi.request.CreateProductRequest;
import br.com.luizcanassa.webclient.client.productapi.response.ProductResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.PostExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductApiClient {
    @PostExchange("/products")
    Mono<Void> createProduct(CreateProductRequest createProductRequest);

    @GetExchange("/products/{id}")
    Mono<ProductResponse> findById(@PathVariable final Long id);

    @GetExchange("/products")
    Flux<ProductResponse> findAll();
}
