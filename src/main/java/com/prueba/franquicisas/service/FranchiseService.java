package com.prueba.franquicisas.service;

import com.prueba.franquicisas.dto.FranchiseRequestDto;
import com.prueba.franquicisas.dto.FranchiseResponseDto;
import com.prueba.franquicisas.exception.ResourceNotFoundException;
import com.prueba.franquicisas.model.Franchise;
import com.prueba.franquicisas.repository.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Servicio con la lógica de negocio para crear y actualizar franquicias.
 */
@Service
@RequiredArgsConstructor
public class FranchiseService {

    /**
     * Interface del repositorio de las franquicias
     */
    private final FranchiseRepository franchiseRepository;

    /**
     * Logica para la creación de una nueva franquicia.
     *
     * @param request datos de la franquicia
     * @return franquicia creada
     */
    public Mono<FranchiseResponseDto> create(FranchiseRequestDto request) {
        Franchise franchise = Franchise.builder()
                .name(request.getName().trim())
                .build();
        return franchiseRepository.save(franchise)
                .map(this::toResponseDto);
    }

    /**
     * Logica para la actualización el nombre de una franquicia existente.
     *
     * @param id identificador de la franquicia
     * @param request datos con el nuevo nombre
     * @return franquicia actualizada
     */
    public Mono<FranchiseResponseDto> update(Long id, FranchiseRequestDto request) {
        return franchiseRepository.findById(id)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Franquicia no encontrada "+id)))
                .flatMap(existingFranchise -> {
                    existingFranchise.setName(request.getName().trim());
                    return franchiseRepository.save(existingFranchise);
                })
                .map(this::toResponseDto);
    }

    /**
     * Lógica para transformar el objeto de salida del api para una franquicia
     * @param savedFranchise franquicia guardada en la db
     * @return datos de respuesta de la franquicia
     */
    private FranchiseResponseDto toResponseDto(Franchise savedFranchise) {
        return FranchiseResponseDto.builder()
                .id(savedFranchise.getId())
                .name(savedFranchise.getName())
                .build();
    }
}
