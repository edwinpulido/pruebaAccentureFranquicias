package com.prueba.franquicisas.controller;

import com.prueba.franquicisas.dto.FranchiseRequestDto;
import com.prueba.franquicisas.dto.FranchiseResponseDto;
import com.prueba.franquicisas.dto.ProductStockResponseDto;
import com.prueba.franquicisas.service.FranchiseService;
import com.prueba.franquicisas.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Controlador para crear franquicias
 */
@RestController
@RequestMapping(value = "/api/v1/franchise")
@RequiredArgsConstructor
@Validated
@Tag(name = "Franchise Controller", description = "Controlador para crear franquicias")
public class FranchiseController {

    private final FranchiseService franchiseService;
    private final ProductService productService;

    @GetMapping(path = "/{franchiseId}/products/stock", produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Obtiene el stock de productos por franquicia", description = "Este endpoint permite obtener el stock de productos asociados a una franquicia específica")
    @ApiResponse(responseCode = "200", description = "Stock de productos obtenido exitosamente")
    public Flux<ProductStockResponseDto> getStockProductsByFranchise(@PathVariable @Positive Long franchiseId) {
        return productService.getStockProductsByFranchise(franchiseId);
    }

    @PostMapping(consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crea una nueva franquicia", description = "Este endpoint permite crear una nueva franquicia en el sistema")
    @ApiResponse(responseCode = "201", description = "Franquicia creada exitosamente")
    public Mono<FranchiseResponseDto> createFranchise(@Valid @RequestBody FranchiseRequestDto request){
        return franchiseService.create(request);
    }

    @PutMapping(path = "/{id}", consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Actualiza una franquicia existente", description = "Este endpoint permite actualizar una franquicia existente en el sistema")
    @ApiResponse(responseCode = "200", description = "Franquicia actualizada exitosamente")
    public Mono<FranchiseResponseDto> updateFranchise(@PathVariable Long id, @Valid @RequestBody FranchiseRequestDto request){
        return franchiseService.update(id, request);
    }
}
