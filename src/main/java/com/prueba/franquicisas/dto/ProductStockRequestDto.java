package com.prueba.franquicisas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para la solicitud de actualización del stock.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductStockRequestDto {

    /**
     * Cantidad del producto.
     */
    @NotNull(message = "El stock del producto es obligatorio")
    @Min(value = 0, message = "El stock del producto no puede ser negativo")
    private Integer stock;
}
