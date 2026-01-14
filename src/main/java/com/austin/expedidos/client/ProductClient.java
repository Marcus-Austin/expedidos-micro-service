package com.austin.expedidos.client;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.austin.expedidos.dto.ProductResponse;

@Service
public class ProductClient {

    private final WebClient webClient = WebClient.create("http://localhost:8081");

    public ProductResponse getProductById(Long productId) {
        return webClient.get()
                .uri("/products/{id}", productId)
                .retrieve()
                .bodyToMono(ProductResponse.class)
                .block();
    }

}
