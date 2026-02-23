package br.com.luizcanassa.webclient.controller;

import br.com.luizcanassa.webclient.client.productapi.response.ProductResponse;
import br.com.luizcanassa.webclient.service.ProductService;
import org.reactivestreams.Publisher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(final ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<Publisher<ProductResponse>> findAll() {
       return ResponseEntity.ok(productService.findAll());
    }
}
