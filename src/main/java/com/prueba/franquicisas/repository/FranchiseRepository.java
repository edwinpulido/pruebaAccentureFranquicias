package com.prueba.franquicisas.repository;

import com.prueba.franquicisas.model.Franchise;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

/**
 * Repositorio para operaciones de persistencia de las franquicias.
 */
public interface FranchiseRepository extends ReactiveCrudRepository<Franchise, Long> {

    Mono<Boolean> existsByName(String name);

    Mono<Franchise> findByName(String name);
}
