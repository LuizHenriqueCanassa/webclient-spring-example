package br.com.luizcanassa.webclient.client.productapi.request;

import java.math.BigDecimal;

public record CreateProductRequest(
    String name,
    String description,
    BigDecimal price
) {
}
