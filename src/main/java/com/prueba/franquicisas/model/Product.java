package com.prueba.franquicisas.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Entidad que persiste los productos.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("products")
public class Product {

    /**
     * Identificador único del producto en la db.
     */
    @Id
    private Long id;

    /**
     * Nombre del producto en la db.
     */
    @Column("name")
    private String name;

    /**
     * Cantidad del producto en la db.
     */
    @Column("stock")
    private Integer stock;

    /**
     * Identificador unico de la sucursal en la db.
     */
    @Column("branch_id")
    private Long branchId;
}
