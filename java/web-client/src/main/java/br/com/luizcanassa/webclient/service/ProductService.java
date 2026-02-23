package br.com.luizcanassa.webclient.service;

import br.com.luizcanassa.webclient.client.productapi.response.ProductResponse;
import reactor.core.publisher.Flux;

public interface ProductService {

    Flux<ProductResponse> findAll();
}
