package com.prueba.franquicisas.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Entidad que persiste las franquicias.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("franchises")
public class Franchise {

    /**
     * Identificador unico de la frnaquicia en la db.
     */
    @Id
    private Long id;

    /**
     * Nombre de la franquicia en la db.
     */
    @Column("name")
    private String name;
}
