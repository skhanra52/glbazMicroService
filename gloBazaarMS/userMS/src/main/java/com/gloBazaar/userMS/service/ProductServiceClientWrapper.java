package com.gloBazaar.userMS.service;

import com.gloBazaar.userMS.client.ProductClient;
import com.gloBazaar.userMS.dto.ProductResponseDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceClientWrapper {

    private final ProductClient productClient;

    public ProductServiceClientWrapper(ProductClient productClient) {
        this.productClient = productClient;
    }

    @CircuitBreaker(name = "productService", fallbackMethod = "getProductsFallback")
    @Retry(name = "productService")
    public List<ProductResponseDTO> getProductsByUserId(Long userId) {
        return productClient.getProductsByUserId(userId);
    }

    // --- Fallback in case productMS is down ---
    public List<ProductResponseDTO> getProductsFallback(Long userId, Throwable t) {
        System.out.println("Fallback triggered due to: " + t.getMessage());
        return List.of(); // return empty list or cached response
    }
}
