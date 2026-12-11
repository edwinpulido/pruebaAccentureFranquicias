package com.prueba.franquicisas.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para representar la respuesta de error.
 */
@Data
@Builder
public class ErrorResponseDto {

    /**
     * Código de error.
     */
    private String error;

    /**
     * Estado HTTP del error.
     */
    private int status;

    /**
     * Mensaje de error.
     */
    private String message;

    /**
     * Detalles adicionales del error.
     */
    private List<String> details;

    /**
     * Fecha y hora del error.
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    private LocalDateTime timestamp;
}
