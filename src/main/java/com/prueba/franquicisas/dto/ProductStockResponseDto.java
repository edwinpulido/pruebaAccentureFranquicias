package com.prueba.franquicisas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para la actualización del stock 
 * y para la consulta de producto con mas stock por sucursal para una frnaquicia.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductStockResponseDto {

    /**
     * Identificador único del producto.
     */
    private long productId;

    /**
     * Nombre del producto
     */
    private String productName;

    /**
     * Cantidad del producto
     */
    private Integer stock;

    /**
     * Identificador unico de la sucursal
     */
    private long branchId;

    /**
     * Nombre de la sucursal
     */
    private String branchName;
}
