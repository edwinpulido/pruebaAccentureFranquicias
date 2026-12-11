package com.prueba.franquicisas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para la franquicia.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FranchiseResponseDto {

    /**
     * Identificador único de la franquicia.
     */
    private Long id;

    /**
     * Nombre de la franquicia.
     */
    private String name;
}
