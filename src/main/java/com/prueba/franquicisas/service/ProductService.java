package com.prueba.franquicisas.service;

import com.prueba.franquicisas.dto.*;
import com.prueba.franquicisas.exception.ResourceNotFoundException;
import com.prueba.franquicisas.model.Product;
import com.prueba.franquicisas.repository.BranchRepository;
import com.prueba.franquicisas.repository.FranchiseRepository;
import com.prueba.franquicisas.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Servicio con la lógica de negocio para administrar productos y su stock.
 */
@Service
@RequiredArgsConstructor
public class ProductService {

    /**
     * Interface del repositorio de productos
     */
    private final ProductRepository productRepository;

    /**
     * Interface del repositorio de de sucursales
     */
    private final BranchRepository branchRepository;

    /**
     * interface del repositorio de franquicias
     */
    private final FranchiseRepository franchiseRepository;

    /**
     * Lógica para obtiener el producto con mayor stock de cada sucursal de una franquicia.
     *
     * @param franchiseId identificador de la franquicia
     * @return productos encontrados ordenados por sucursal
     */
    public Flux<ProductStockResponseDto> getStockProductsByFranchise(Long franchiseId) {
        return franchiseRepository.existsById(franchiseId)
                .flatMapMany(exists -> exists
                        ? productRepository.stockProductsByFranchiseId(franchiseId)
                        : Flux.error(new ResourceNotFoundException("Franquicia no encontrada " + franchiseId)));
    }

    /**
     * lógica para crea un producto asociado a una sucursal existente.
     *
     * @param branchId identificador de la sucursal
     * @param request datos del producto
     * @return producto creado
     */
    public Mono<ProductResponseDto> create(Long branchId, ProductRequestDto request){
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal no encontrada " + branchId)))
                .flatMap(branch -> {
                    Product product = Product.builder()
                            .name(request.getName() != null ? request.getName().trim() : null)
                            .stock(request.getStock() != null ? request.getStock() : 0)
                            .branchId(branchId)
                            .build();
                    return productRepository.save(product);
                })
                .map(this::toResponseDto);
    }

    /**
     * Logica para actualizar el nombre de un producto existente.
     *
     * @param productId identificador del producto
     * @param request datos con el nuevo nombre
     * @return producto actualizado
     */
    public Mono<ProductResponseDto> update(Long productId, ProductNameRequestDto request) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Producto no encontrado " + productId)))
                .flatMap(existingProduct -> {
                    existingProduct.setName(request.getName() != null ? request.getName().trim() : existingProduct.getName());
                    return productRepository.save(existingProduct);
                })
                .map(this::toResponseDto);
    }

    /**
     * Logica para actualizar la cantidad disponible de un producto.
     *
     * @param productId identificador del producto
     * @param request nuevo stock del producto
     * @return producto actualizado con su sucursal
     */
    public Mono<ProductStockResponseDto> updateStock(Long productId, ProductStockRequestDto request) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Producto no encontrado " + productId)))
                .flatMap(existingProduct -> {
                    existingProduct.setStock(request.getStock());
                    return productRepository.save(existingProduct);
                })
                .flatMap(saved -> branchRepository.findById(saved.getBranchId())
                        .map(branch -> toStockResponseDto(saved, branch.getName()))
                        .switchIfEmpty(Mono.fromSupplier(() -> toStockResponseDto(saved, null))));
    }

    /**
     * Logica para eliminar un producto existente.
     *
     * @param id identificador del producto
     * @return señal de finalización al completar la operación
     */
    public Mono<Void> delete(Long id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Producto no encontrado " + id)))
                .flatMap(productRepository::delete);
    }

    /**
     * Lógica para transforma el producto con mayor stock
     * y el nombre de su sucursal en el DTO de respuesta de la API.
     * @param product producto con mayor stock seleccionado para la sucursal
     * @param branchName nombre de la sucursal asociada al producto
     * @return datos de respuesta del producto y nombre de la sucursal
     */
    private ProductStockResponseDto toStockResponseDto(Product product, String branchName) {
        return ProductStockResponseDto.builder()
                .productId(product.getId())
                .productName(product.getName())
                .stock(product.getStock())
                .branchId(product.getBranchId())
                .branchName(branchName)
                .build();
    }

    /**
     * Lógica para transformar el objeto de salida del api para un producto
     * @param savedProduct producto guardado en la db
     * @return datos de respuesta del producto
     */
    private ProductResponseDto toResponseDto(Product savedProduct) {
        return ProductResponseDto.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .stock(savedProduct.getStock())
                .branchId(savedProduct.getBranchId())
                .build();
    }

}
