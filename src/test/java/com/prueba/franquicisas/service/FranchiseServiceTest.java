package com.prueba.franquicisas.service;

import com.prueba.franquicisas.dto.FranchiseRequestDto;
import com.prueba.franquicisas.exception.ResourceNotFoundException;
import com.prueba.franquicisas.model.Franchise;
import com.prueba.franquicisas.repository.FranchiseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FranchiseServiceTest {

    @Mock
    private FranchiseRepository franchiseRepository;

    @InjectMocks
    private FranchiseService franchiseService;

    @Test
    void createShouldSaveAndReturnFranchiseResponseDto() {
        FranchiseRequestDto request = FranchiseRequestDto.builder()
                .name("  Franquicia Central  ")
                .build();

        Franchise savedEntity = Franchise.builder()
                .id(1L)
                .name("Franquicia Central")
                .build();

        when(franchiseRepository.save(any(Franchise.class)))
                .thenReturn(Mono.just(savedEntity));

        StepVerifier.create(franchiseService.create(request))
                .expectNextMatches(response ->
                        response.getId().equals(1L)
                                && "Franquicia Central".equals(response.getName()))
                .verifyComplete();

        verify(franchiseRepository).save(any(Franchise.class));
    }

    @Test
    void updateShouldUpdateNameWhenFranchiseExists() {
        Long franchiseId = 1L;
        FranchiseRequestDto request = FranchiseRequestDto.builder()
                .name("  Franquicia Norte  ")
                .build();

        Franchise existingEntity = Franchise.builder()
                .id(franchiseId)
                .name("Franquicia Vieja")
                .build();

        Franchise updatedEntity = Franchise.builder()
                .id(franchiseId)
                .name("Franquicia Norte")
                .build();

        when(franchiseRepository.findById(franchiseId)).thenReturn(Mono.just(existingEntity));
        when(franchiseRepository.save(any(Franchise.class)))
                .thenReturn(Mono.just(updatedEntity));

        StepVerifier.create(franchiseService.update(franchiseId, request))
                .expectNextMatches(response ->
                        response.getId().equals(franchiseId)
                                && "Franquicia Norte".equals(response.getName()))
                .verifyComplete();

        verify(franchiseRepository).findById(franchiseId);
        verify(franchiseRepository).save(any(Franchise.class));
    }

    @Test
    void updateShouldThrowResourceNotFoundWhenFranchiseDoesNotExist() {
        Long franchiseId = 99L;
        FranchiseRequestDto request = FranchiseRequestDto.builder()
                .name("Franquicia Nueva")
                .build();

        when(franchiseRepository.findById(franchiseId)).thenReturn(Mono.empty());

        StepVerifier.create(franchiseService.update(franchiseId, request))
                .expectError(ResourceNotFoundException.class)
                .verify();

        verify(franchiseRepository).findById(franchiseId);
    }
}