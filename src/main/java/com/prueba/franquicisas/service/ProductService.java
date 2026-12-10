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

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final BranchRepository branchRepository;
    private final FranchiseRepository franchiseRepository;

    public Flux<ProductStockResponseDto> getStockProductsByFranchise(Long franchiseId) {
        return franchiseRepository.existsById(franchiseId)
                .flatMapMany(exists -> exists
                        ? productRepository.stockProductsByFranchiseId(franchiseId)
                        : Flux.error(new ResourceNotFoundException("Franquicia no encontrada " + franchiseId)));
    }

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

    public Mono<ProductResponseDto> update(Long productId, ProductNameRequestDto request) {
        return productRepository.findById(productId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Producto no encontrado " + productId)))
                .flatMap(existingProduct -> {
                    existingProduct.setName(request.getName() != null ? request.getName().trim() : existingProduct.getName());
                    return productRepository.save(existingProduct);
                })
                .map(this::toResponseDto);
    }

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

    public Mono<Void> delete(Long id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Producto no encontrado " + id)))
                .flatMap(productRepository::delete);
    }

    private ProductStockResponseDto toStockResponseDto(Product product, String branchName) {
        return ProductStockResponseDto.builder()
                .productId(product.getId())
                .productName(product.getName())
                .stock(product.getStock())
                .branchId(product.getBranchId())
                .branchName(branchName)
                .build();
    }

    private ProductResponseDto toResponseDto(Product savedProduct) {
        return ProductResponseDto.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .stock(savedProduct.getStock())
                .branchId(savedProduct.getBranchId())
                .build();
    }

}
