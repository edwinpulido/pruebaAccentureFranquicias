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

/**
 * Servicio con la lógica de negocio para crear y actualizar sucursales.
 */
@Service
@RequiredArgsConstructor
public class BranchService {

    /**
     * Interface del Repositorio de las sucursales
     */
    private final BranchRepository branchRepository;

    /**
     * Interface del repositorio de las franquicias
     */
    private final FranchiseRepository franchiseRepository;

    /**
     * Lógica para la creación de una sucursal asociada a una franquicia existente.
     *
     * @param franchiseId identificador de la franquicia
     * @param request datos de la sucursal
     * @return sucursal creada
     */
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

    /**
     * Logica para actualizar el nombre de una sucursal existente.
     *
     * @param branchId identificador de la sucursal
     * @param request datos con el nuevo nombre
     * @return sucursal actualizada
     */
    public Mono<BranchResponseDto> update(Long branchId, BranchRequestDto request) {
        return branchRepository.findById(branchId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Sucursal no encontrada " + branchId)))
                .flatMap(existingBranch -> {
                    existingBranch.setName(request.getName() != null ? request.getName().trim() : existingBranch.getName());
                    return branchRepository.save(existingBranch);
                })
                .map(this::toResponseDto);
    }

    /**
     * Lógica para transformar el objeto de salida del api para una sucursal
     * @param savedBranch sucursal guardada en la db
     * @return datos de respuesta de la sucursal
     */
    private BranchResponseDto toResponseDto(Branch savedBranch) {
        return BranchResponseDto.builder()
                .id(savedBranch.getId())
                .name(savedBranch.getName())
                .franchiseId(savedBranch.getFranchiseId())
                .build();
    }
}
