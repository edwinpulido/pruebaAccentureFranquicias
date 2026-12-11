package com.prueba.franquicisas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la solicitud de creación de una franquicia.
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FranchiseRequestDto {

    /**
     * Nombre de la franquicia.
     */
    @NotBlank(message = "El nombre de la franquicia es obligatorio")
    private String name;
}
