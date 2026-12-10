package com.prueba.franquicisas.controller;

import com.prueba.franquicisas.dto.BranchRequestDto;
import com.prueba.franquicisas.dto.BranchResponseDto;
import com.prueba.franquicisas.service.BranchService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@WebFluxTest(BranchController.class)
class BranchControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private BranchService branchService;

    @Test
    void createBranch() {
        BranchRequestDto request = new BranchRequestDto();
        request.setName("Sucursal Prueba");

        BranchResponseDto response = BranchResponseDto.builder()
                .id(1L)
                .name("Sucursal Prueba")
                .build();
        when(branchService.create(eq(1L), any(BranchRequestDto.class))).thenReturn(Mono.just(response));

        webTestClient.post()
                .uri("/api/v1/branch/1/branch")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.name").isEqualTo("Sucursal Prueba");
    }

    @Test
    void updateBranch() {
        BranchRequestDto request = new BranchRequestDto();
        request.setName("Sucursal actualizada");

        BranchResponseDto response = BranchResponseDto.builder()
                .id(1L)
                .name("Sucursal actualizada")
                .build();
        when(branchService.update(eq(1L), any(BranchRequestDto.class))).thenReturn(Mono.just(response));

        webTestClient.put()
                .uri("/api/v1/branch/1")
                .bodyValue(request)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.name").isEqualTo("Sucursal actualizada");
    }
}