package com.prueba.franquicisas.service;

import com.prueba.franquicisas.dto.BranchRequestDto;
import com.prueba.franquicisas.dto.BranchResponseDto;
import com.prueba.franquicisas.exception.ResourceNotFoundException;
import com.prueba.franquicisas.model.Branch;
import com.prueba.franquicisas.repository.BranchRepository;
import com.prueba.franquicisas.repository.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class BranchService {

    private final BranchRepository branchRepository;
    private final FranchiseRepository franchiseRepository;

    public Mono<BranchResponseDto> create(Long franchiseId, BranchRequestDto request){
        return franchiseRepository.findById(franchiseId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franquicia no encontrada " + franchiseId)))
                .flatMap(franchise -> {
                    Branch branch = Branch.builder()
                            .name(request.getName() != null ? request.getName().trim() : null)
                            .franchiseId(franchiseId)
                            .build();
                    return branchRepository.save(branch);
                })
                .map(this::toResponseDto);
    }

    public Mono<BranchResponseDto> update(Long branchId, BranchRequestDto request) {
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal no encontrada " + branchId)))
                .flatMap(existingBranch -> {
                    existingBranch.setName(request.getName() != null ? request.getName().trim() : existingBranch.getName());
                    return branchRepository.save(existingBranch);
                })
                .map(this::toResponseDto);
    }

    private BranchResponseDto toResponseDto(Branch savedBranch) {
        return BranchResponseDto.builder()
                .id(savedBranch.getId())
                .name(savedBranch.getName())
                .franchiseId(savedBranch.getFranchiseId())
                .build();
    }
}
