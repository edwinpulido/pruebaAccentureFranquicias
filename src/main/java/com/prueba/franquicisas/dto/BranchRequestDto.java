package com.prueba.franquicisas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la solicitud de creación o actualización de una sucursal.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BranchRequestDto {

    /**
     * Nombre de la sucursal.
     */
    @NotBlank(message = "El nombre de la sucursal es obligatorio")
    private String name;
}
