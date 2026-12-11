package com.prueba.franquicisas.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Entidad que persiste las sucursales.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("branches")
public class Branch {

    /**
     * Identificador unico de la sucursal en la db.
     */
    @Id
    private Long id;

    /**
     * Nombre de la sucursal en la db.
     */
    @Column("name")
    private String name;

    /**
     * Identificador unico de la franquicia en la db.
     */
    @Column("franchise_id")
    private Long franchiseId;

}
