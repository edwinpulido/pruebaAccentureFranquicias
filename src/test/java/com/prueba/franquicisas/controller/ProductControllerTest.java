package com.prueba.franquicisas.controller;

import com.prueba.franquicisas.dto.*;
import com.prueba.franquicisas.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@WebFluxTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private ProductService productService;

    @Test
    void createProduct() {
        ProductRequestDto request = new ProductRequestDto();
        request.setName("Producto prueba");
        request.setStock(100);

        ProductResponseDto response = ProductResponseDto.builder()
                .id(1L)
                .name("Producto prueba")
                .stock(100)
                .branchId(1L)
                .build();

        when(productService.create(eq(1L),any(ProductRequestDto.class))).thenReturn(Mono.just(response));

        webTestClient.post()
                .uri("/api/v1/product/1/product")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.name").isEqualTo("Producto prueba")
                .jsonPath("$.stock").isEqualTo(100)
                .jsonPath("$.branchId").isEqualTo(1);
    }

    @Test
    void updateProduct() {
        ProductNameRequestDto request = new ProductNameRequestDto();
        request.setName("Producto actualizado");

        ProductResponseDto response = ProductResponseDto.builder()
                .id(1L)
                .name("Producto actualizado")
                .stock(100)
                .branchId(1L)
                .build();

        when(productService.update(eq(1L),any(ProductNameRequestDto.class))).thenReturn(Mono.just(response));

        webTestClient.patch()
                .uri("/api/v1/product/1/name")
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.name").isEqualTo("Producto actualizado")
                .jsonPath("$.stock").isEqualTo(100)
                .jsonPath("$.branchId").isEqualTo(1);

    }

    @Test
    void updateStock() {
        ProductStockRequestDto request = new ProductStockRequestDto();
        request.setStock(150);

        ProductStockResponseDto response = ProductStockResponseDto.builder()
                .productId(1L)
                .productName("Producto prueba")
                .stock(150)
                .branchId(1L)
                .branchName("Sucursal prueba")
                .build();

        when(productService.updateStock(eq(1L),any(ProductStockRequestDto.class))).thenReturn(Mono.just(response));

        webTestClient.patch()
                .uri("/api/v1/product/1/stock")
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.productId").isEqualTo(1)
                .jsonPath("$.productName").isEqualTo("Producto prueba")
                .jsonPath("$.stock").isEqualTo(150)
                .jsonPath("$.branchId").isEqualTo(1)
                .jsonPath("$.branchName").isEqualTo("Sucursal prueba");
    }

    @Test
    void deleteProduct() {
        when(productService.delete(1L)).thenReturn(Mono.empty());

        webTestClient.delete()
                .uri("/api/v1/product/1")
                .exchange()
                .expectStatus().isNoContent();
    }
}