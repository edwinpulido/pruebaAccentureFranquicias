package com.prueba.franquicisas.service;

import com.prueba.franquicisas.dto.ProductNameRequestDto;
import com.prueba.franquicisas.dto.ProductRequestDto;
import com.prueba.franquicisas.dto.ProductStockRequestDto;
import com.prueba.franquicisas.dto.ProductStockResponseDto;
import com.prueba.franquicisas.model.Branch;
import com.prueba.franquicisas.model.Product;
import com.prueba.franquicisas.repository.BranchRepository;
import com.prueba.franquicisas.repository.FranchiseRepository;
import com.prueba.franquicisas.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    void getShouldReturnProductWhenItExists() {
        Long franchiseId = 1L;
        ProductStockResponseDto stockResponse = ProductStockResponseDto.builder()
                .productId(1L)
                .productName("Producto de prueba")
                .stock(10)
                .branchId(1L)
                .branchName("Sucursal de prueba")
                .build();

        when(franchiseRepository.existsById(franchiseId))
                .thenReturn(Mono.just(Boolean.TRUE));
        when(productRepository.stockProductsByFranchiseId(franchiseId))
                .thenReturn(Flux.just(stockResponse));

        StepVerifier.create(productService.getStockProductsByFranchise(franchiseId))
                .expectNextMatches(response ->
                        Long.valueOf(1L).equals(response.getProductId())
                                && "Producto de prueba".equals(response.getProductName())
                                && Integer.valueOf(10).equals(response.getStock())
                                && Long.valueOf(1L).equals(response.getBranchId()))
                .verifyComplete();

        verify(franchiseRepository).existsById(franchiseId);
        verify(productRepository).stockProductsByFranchiseId(franchiseId);
    }

    @Test
    void createShouldSaveAndReturnProductResponse() {
        ProductRequestDto request = ProductRequestDto.builder()
                .name("Producto de prueba")
                .stock(10)
                .build();

        Branch existingBranch = Branch.builder()
                .id(1L)
                .name("Sucursal de prueba")
                .build();

        when(branchRepository.findById(1L))
                .thenReturn(Mono.just(existingBranch));

        Product savedEntity = Product.builder()
                .id(1L)
                .name("Producto de prueba")
                .stock(10)
                .branchId(1L)
                .build();

        when(productRepository.save(any(Product.class)))
                .thenReturn(Mono.just(savedEntity));

        StepVerifier.create(productService.create(1L, request))
                .expectNextMatches(response ->
                        response.getId().equals(1L)
                                && "Producto de prueba".equals(response.getName())
                                && Integer.valueOf(10).equals(response.getStock())
                                && Long.valueOf(1L).equals(response.getBranchId()))
                .verifyComplete();

        verify(branchRepository).findById(1L);
        verify(productRepository).save(argThat(product ->
                product.getId() == null
                        && "Producto de prueba".equals(product.getName())
                        && Integer.valueOf(10).equals(product.getStock())
                        && Long.valueOf(1L).equals(product.getBranchId())));
    }

    @Test
    void updateShouldUpdateNameWhenProductExists() {
        long productId = 1L;
        ProductNameRequestDto request = ProductNameRequestDto.builder()
                .name("Producto Actualizado")
                .build();
        Product existingEntity = Product.builder()
                .id(productId)
                .name("Producto Viejo")
                .stock(5)
                .branchId(1L)
                .build();
        Product updatedEntity = Product.builder()
                .id(productId)
                .name("Producto Actualizado")
                .stock(5)
                .branchId(1L)
                .build();

        when(productRepository.findById(productId))
                .thenReturn(Mono.just(existingEntity));
        when(productRepository.save(any(Product.class)))
                .thenReturn(Mono.just(updatedEntity));
        StepVerifier.create(productService.update(1L, request))
                .expectNextMatches(response ->
                        response.getId().equals(productId)
                                && "Producto Actualizado".equals(response.getName())
                                && Integer.valueOf(5).equals(response.getStock())
                                && Long.valueOf(1L).equals(response.getBranchId()))
                .verifyComplete();
    }

    @Test
    void updateShouldUpdateStockWhenProductExists() {
        Long productId = 1L;
        ProductStockRequestDto request = ProductStockRequestDto.builder()
                .stock(20)
                .build();

        Product existingEntity = Product.builder()
                .id(productId)
                .name("Producto de prueba")
                .stock(10)
                .branchId(1L)
                .build();

        Product updatedEntity = Product.builder()
                .id(productId)
                .name("Producto de prueba")
                .stock(20)
                .branchId(1L)
                .build();

        Branch branch = Branch.builder()
                .id(1L)
                .name("Sucursal de prueba")
                .build();

        when(productRepository.findById(productId))
                .thenReturn(Mono.just(existingEntity));
        when(productRepository.save(any(Product.class)))
                .thenReturn(Mono.just(updatedEntity));
        when(branchRepository.findById(1L))
                .thenReturn(Mono.just(branch));

        StepVerifier.create(productService.updateStock(1L, request))
                .expectNextMatches(response ->
                        response.getProductId() == productId
                                && "Producto de prueba".equals(response.getProductName())
                                && Integer.valueOf(20).equals(response.getStock())
                                && Long.valueOf(1L).equals(response.getBranchId())
                                && "Sucursal de prueba".equals(response.getBranchName()))
                .verifyComplete();

        verify(productRepository).findById(productId);
        verify(productRepository).save(argThat(product ->
                Integer.valueOf(20).equals(product.getStock())));
        verify(branchRepository).findById(1L);
    }

    @Test
    void deleteShouldRemoveProductWhenItExists() {
        Long productId = 1L;

        Product existingEntity = Product.builder()
                .id(productId)
                .name("Producto de prueba")
                .stock(10)
                .branchId(1L)
                .build();

        when(productRepository.findById(productId))
                .thenReturn(Mono.just(existingEntity));
        when(productRepository.delete(existingEntity))
                .thenReturn(Mono.empty());

        StepVerifier.create(productService.delete(productId))
                .verifyComplete();

        verify(productRepository).findById(productId);
        verify(productRepository).delete(existingEntity);
    }
}