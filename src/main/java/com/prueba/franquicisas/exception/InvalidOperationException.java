package com.prueba.franquicisas.exception;

/**
 * Indica que no puede ejecutarse una operación solicitada.
 */
public class InvalidOperationException extends RuntimeException {

    /**
     * Crea la excepción con un mensaje descriptivo.
     *
     * @param message descripción de la operación inválida
     */
    public InvalidOperationException(String message) {
        super(message);
    }

    /**
     * Crea la excepción con un mensaje y su causa origen.
     *
     * @param message descripción de la operación inválida
     * @param cause excepción que originó el problema
     */
    public InvalidOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
