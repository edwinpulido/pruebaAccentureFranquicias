package com.prueba.franquicisas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la respuesta de una sucursal.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchResponseDto {
    /**
     * Identificador único de la sucursal.
     */
    private Long id;

    /**
     * Nombre de la sucursal.
     */
    private String name;

    /**
     * Identificador de la franquicia a la que pertenece la sucursal.
     */
    private long franchiseId;
}
