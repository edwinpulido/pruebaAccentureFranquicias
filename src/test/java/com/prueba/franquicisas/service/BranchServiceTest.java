package com.prueba.franquicisas.service;

import com.prueba.franquicisas.dto.BranchRequestDto;
import com.prueba.franquicisas.model.Branch;
import com.prueba.franquicisas.model.Franchise;
import com.prueba.franquicisas.repository.BranchRepository;
import com.prueba.franquicisas.repository.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BranchServiceTest {

    @Mock
    private BranchRepository branchRepository;

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private BranchService branchService;

    @Test
    void createShouldSaveAndReturnBranchResponseDto() {
        BranchRequestDto request = BranchRequestDto.builder()
                .name("Sucursal Central")
                .build();

        Franchise existingFranchise = Franchise.builder()
                .id(1L)
                .name("Franquicia Central")
                .build();

        when(franchiseRepository.findById(1L))
                .thenReturn(Mono.just(existingFranchise));

        Branch savedEntity = Branch.builder()
                .id(1L)
                .name("Sucursal Central")
                .franchiseId(1L)
                .build();

        when(branchRepository.save(any(Branch.class)))
                .thenReturn(Mono.just(savedEntity));

        StepVerifier.create(branchService.create(1L,request))
                .expectNextMatches(response ->
                        response.getId().equals(1L)
                                && "Sucursal Central".equals(response.getName())
                                && response.getFranchiseId() == (1L))
                .verifyComplete();
        verify(franchiseRepository).findById(1L);
        verify(branchRepository).save(any(Branch.class));
    }

    @Test
    void updateShouldUpdateNameWhenBranchExists() {
        Long branchId = 1L;
        BranchRequestDto request = BranchRequestDto.builder()
                .name("Sucursal Norte")
                .build();

        Branch existingEntity = Branch.builder()
                .id(branchId)
                .name("Sucursal Vieja")
                .franchiseId(1L)
                .build();

        Branch updatedEntity = Branch.builder()
                .id(branchId)
                .name("Sucursal Norte")
                .franchiseId(1L)
                .build();

        when(branchRepository.findById(branchId))
                .thenReturn(Mono.just(existingEntity));

        when(branchRepository.save(any(Branch.class)))
                .thenReturn(Mono.just(updatedEntity));

        StepVerifier.create(branchService.update(branchId, request))
                .expectNextMatches(response ->
                        response.getId().equals(branchId)
                                && "Sucursal Norte".equals(response.getName())
                                && response.getFranchiseId() == (1L))
                .verifyComplete();

        verify(branchRepository).findById(branchId);
        verify(branchRepository).save(any(Branch.class));
    }
}