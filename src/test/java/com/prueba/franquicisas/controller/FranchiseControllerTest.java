package com.prueba.franquicisas.controller;

import com.prueba.franquicisas.dto.FranchiseRequestDto;
import com.prueba.franquicisas.dto.FranchiseResponseDto;
import com.prueba.franquicisas.service.FranchiseService;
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

@WebFluxTest(FranchiseController.class)
class FranchiseControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private FranchiseService franchiseService;

    @MockitoBean
    private ProductService productService;

    @Test
    void getStockProductsByFranchise() {
        Long franchiseId = 1L;

        webTestClient.get()
                .uri("/api/v1/franchise/{franchiseId}/products/stock", franchiseId)
                .exchange()
                .expectStatus().isOk();

    }

    @Test
    void create() {
        FranchiseRequestDto request = new FranchiseRequestDto();
        request.setName("Franquicia Prueba");

        FranchiseResponseDto response = FranchiseResponseDto.builder()
                .id(1L)
                .name("Franquicia Prueba")
                .build();

        when(franchiseService.create(any(FranchiseRequestDto.class))).thenReturn(Mono.just(response));

        webTestClient.post()
                .uri("/api/v1/franchise")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.name").isEqualTo("Franquicia Prueba");
    }

    @Test
    void update() {
        FranchiseRequestDto request = new FranchiseRequestDto();
        request.setName("Franquicia actualizada");

        FranchiseResponseDto response = FranchiseResponseDto.builder()
                .id(1L)
                .name("Franquicia actualizada")
                .build();

        when(franchiseService.update(eq(1L), any(FranchiseRequestDto.class))).thenReturn(Mono.just(response));

        webTestClient.put()
                .uri("/api/v1/franchise/{id}", 1L)
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.name").isEqualTo("Franquicia actualizada");
    }
}