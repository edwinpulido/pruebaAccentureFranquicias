package com.prueba.franquicisas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductStockResponseDto {
    private long productId;
    private String productName;
    private Integer stock;
    private long branchId;
    private String branchName;
}
