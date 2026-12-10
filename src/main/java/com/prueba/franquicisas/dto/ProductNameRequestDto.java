package com.prueba.franquicisas.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductNameRequestDto {

    @NotBlank(message = "El nombre del producto es obligatorio")
    private String name;
}
