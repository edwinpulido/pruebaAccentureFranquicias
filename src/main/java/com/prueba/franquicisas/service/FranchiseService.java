package com.prueba.franquicisas.service;

import com.prueba.franquicisas.dto.FranchiseRequestDto;
import com.prueba.franquicisas.dto.FranchiseResponseDto;
import com.prueba.franquicisas.exception.ResourceNotFoundException;
import com.prueba.franquicisas.model.Franchise;
import com.prueba.franquicisas.repository.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class FranchiseService {

    private final FranchiseRepository franchiseRepository;

    public Mono<FranchiseResponseDto> create(FranchiseRequestDto request) {
        Franchise franchise = Franchise.builder()
                .name(request.getName().trim())
                .build();
        return franchiseRepository.save(franchise)
                .map(this::toResponseDto);
    }

    public Mono<FranchiseResponseDto> update(Long id, FranchiseRequestDto request) {
        return franchiseRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franquicia no encontrada "+id)))
                .flatMap(existingFranchise -> {
                    existingFranchise.setName(request.getName().trim());
                    return franchiseRepository.save(existingFranchise);
                })
                .map(this::toResponseDto);
    }

    private FranchiseResponseDto toResponseDto(Franchise savedFranchise) {
        return FranchiseResponseDto.builder()
                .id(savedFranchise.getId())
                .name(savedFranchise.getName())
                .build();
    }
}
