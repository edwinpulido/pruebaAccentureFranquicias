package com.prueba.franquicisas.exception;

/**
 * Indica que no existe el recurso solicitado.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Crea la excepción con el detalle del recurso no encontrado.
     *
     * @param message descripción del recurso faltante
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
