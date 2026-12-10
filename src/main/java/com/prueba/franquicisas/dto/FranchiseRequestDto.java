package com.prueba.franquicisas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FranchiseRequestDto {
    @NotBlank(message = "El nombre de la franquicia es obligatorio")
    private String name;
}
