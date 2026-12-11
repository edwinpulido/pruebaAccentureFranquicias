package com.prueba.franquicisas.controller;

import com.prueba.franquicisas.dto.BranchRequestDto;
import com.prueba.franquicisas.dto.BranchResponseDto;
import com.prueba.franquicisas.service.BranchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * Controlador REST para manejar operaciones relacionadas con sucursales.
 */
@RestController
@RequestMapping(value = "/api/v1/branch")
@RequiredArgsConstructor
@Validated
@Tag(name = "Branch Controller", description = "Controlador REST para manejar operaciones relacionadas con sucursales")
public class BranchController {

    /**
     * Servicio para manejar la lógica de negocio de las sucursales
     */
    private final BranchService branchService;

    /**
     * Endpoint para crear una nueva sucursal
     *
     * @param franchiseId ID de la franquicia a la que pertenece la sucursal
     * @param request DTO con los datos de la sucursal a crear
     * @return Mono de BranchResponseDto con los datos de la sucursal creada
     */
    @PostMapping(value = "/{franchiseId}/branch", consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crea una nueva sucursal", description = "Este endpoint permite crear una nueva sucursal en el sistema")
    @ApiResponse(responseCode = "201", description = "Sucursal creada exitosamente")
    public Mono<BranchResponseDto> createBranch(@PathVariable Long franchiseId, @Valid @RequestBody BranchRequestDto request){
        return branchService.create(franchiseId, request);
    }

    /**
     * Endpoint para actualizar una sucursal existente
     *
     * @param branchId ID de la sucursal a actualizar
     * @param request DTO con los datos de la sucursal a actualizar
     * @return Mono de BranchResponseDto con los datos de la sucursal actualizada
     */
    @PutMapping(value = "/{branchId}", consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Actualiza una sucursal existente", description = "Este endpoint permite actualizar una sucursal existente en el sistema")
    @ApiResponse(responseCode = "200", description = "Sucursal actualizada exitosamente")
    public Mono<BranchResponseDto> updateBranch(@PathVariable Long branchId, @Valid @RequestBody BranchRequestDto request){
        return branchService.update(branchId, request);
    }

}
