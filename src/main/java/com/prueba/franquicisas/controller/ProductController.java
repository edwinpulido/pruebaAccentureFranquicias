package com.prueba.franquicisas.controller;

import com.prueba.franquicisas.dto.*;
import com.prueba.franquicisas.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * Controlador REST para manejar operaciones relacionadas con productos.
 */
@RestController
@RequestMapping(value = "/api/v1/product")
@RequiredArgsConstructor
@Validated
@Tag(name = "Product Controller", description = "Controlador REST para manejar operaciones relacionadas con productos")
public class ProductController {

    /**
     * Servicio para manejar la logica relacionada con productos
     */
    private final ProductService productService;

    /**
     * Endpoint para crear un nuevo producto
     *
     * @param branchId ID de la sucursal a la que pertenece el producto
     * @param request DTO con los datos del producto a crear
     * @return Mono de ProductResponseDto con los datos del producto creado
     */
    @PostMapping(value = "/{branchId}/product", consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crea un nuevo producto", description = "Este endpoint permite crear un nuevo producto en el sistema")
    @ApiResponse(responseCode = "201", description = "Producto creado exitosamente")
    public Mono<ProductResponseDto> createProduct(@PathVariable Long branchId, @Valid @RequestBody ProductRequestDto request){
        return productService.create(branchId, request);
    }

    /**
     * Endpoint para actualizar el nombre de un producto existente
     *
     * @param productId ID del producto a actualizar
     * @param request DTO con el nuevo nombre del producto
     * @return Mono de ProductResponseDto con los datos del producto actualizado
     */
    @PatchMapping(value = "/{productId}/name", consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Actualiza el nombre de un producto existente", description = "Este endpoint permite actualizar el nombre de un producto existente en el sistema")
    @ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente")
    public Mono<ProductResponseDto> updateProduct(@PathVariable Long productId, @Valid @RequestBody ProductNameRequestDto request){
        return productService.update(productId, request);
    }

    /**
     * Endpoint para actualizar el stock de un producto existente
     *
     * @param productId ID del producto a actualizar
     * @param requestStok DTO con el nuevo stock del producto
     * @return Mono de ProductStockResponseDto con los datos del producto actualizado
     */
    @PatchMapping(value = "/{productId}/stock", consumes = "application/json", produces = "application/json")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Actualiza el stock de un producto existente", description = "Este endpoint permite actualizar el stock de un producto existente en el sistema")
    @ApiResponse(responseCode = "200", description = "Stock actualizado exitosamente")
    public Mono<ProductStockResponseDto> updateStock(@PathVariable Long productId, @Valid @RequestBody ProductStockRequestDto requestStok){
        return productService.updateStock(productId, requestStok);
    }

    /**
     * Endpoint para eliminar un producto existente
     *
     * @param productId ID del producto a eliminar
     * @return Mono<Void> indicando que la operación se completó exitosamente
     */
    @DeleteMapping(value = "/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Elimina un producto", description = "Este endpoint permite eliminar un producto existente en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Producto eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Producto no encontrado")
    })
    public Mono<Void> deleteProduct(@PathVariable Long productId){
        return productService.delete(productId);
    }

}
