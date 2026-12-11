package com.prueba.franquicisas.repository;

import com.prueba.franquicisas.dto.ProductStockResponseDto;
import com.prueba.franquicisas.model.Product;
import org.reactivestreams.Publisher;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

/**
 * Repositorio para operaciones de persistencia de los productos
 */
public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {

    @Query("""
            SELECT DISTINCT ON (b.id)
                b.id AS branch_id,
                b.name AS branch_name,
                p.id AS product_id,
                p.name AS product_name,
                p.stock AS stock
            FROM branches b
            JOIN products p ON p.branch_id = b.id
            WHERE b.franchise_id = :franchiseId
            ORDER BY b.id, p.stock DESC, p.id ASC
            """)
    /**
     * Consulta el producto con mayor stock de cada sucursal de una franquicia.
     *
     * @param franchiseId identificador de la franquicia
     * @return flujo reactivo de productos y sucursales
     */
    Flux<ProductStockResponseDto> stockProductsByFranchiseId(@Param("franchiseId") Long franchiseId);
}
