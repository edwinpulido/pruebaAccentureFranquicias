package com.prueba.franquicisas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para el producto.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {

    /**
     * Identificador único del producto.
     */
    private Long id;

    /**
     * Nombre del producto.
     */
    private String name;

    /**
     * Cantidad del producto.
     */
    private Integer stock;

    /**
     * Identificador único de la sucursal.
     */
    private Long branchId;
}
