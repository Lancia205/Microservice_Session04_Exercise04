package com.example.orderservice.controller;

import com.example.orderservice.exception.ApiResponseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

@RestController
public class DiscoveryController {

    private final RestClient restClient;

    public DiscoveryController(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    @GetMapping("/api/orders/products")
    public ResponseEntity<?> getProducts() {

        try {
            Object result = restClient.get()
                    .uri("http://product-service/api/products")
                    .retrieve()
                    .body(Object.class);

            return ResponseEntity.ok(result);

        } catch (ResourceAccessException e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                    .body(new ApiResponseError(
                            503, "PRODUCT-SERVICE is unavailable"
                    ));
        }
    }
}