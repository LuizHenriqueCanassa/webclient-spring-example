package br.com.luizcanassa.webclient.service.impl;

import br.com.luizcanassa.webclient.client.productapi.ProductApiClient;
import br.com.luizcanassa.webclient.client.productapi.response.ProductResponse;
import br.com.luizcanassa.webclient.service.ProductService;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductApiClient productApiClient;

    public ProductServiceImpl(final ProductApiClient productApiClient) {
        this.productApiClient = productApiClient;
    }

    @Override
    public Flux<ProductResponse> findAll() {
        return productApiClient.findAll();
    }
}
