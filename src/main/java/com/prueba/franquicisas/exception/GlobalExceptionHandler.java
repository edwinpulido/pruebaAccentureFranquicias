package com.prueba.franquicisas.exception;

import com.prueba.franquicisas.dto.ErrorResponseDto;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Convierte las excepciones de la API en respuestas HTTP estructuradas.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja las solicitudes de recursos no encontrados.
     *
     * @param ex excepción que contiene el detalle del recurso faltante
     * @return respuesta HTTP 404 con la información del error
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotFound(ResourceNotFoundException ex) {
        String details = ex.getMessage() != null ? ex.getMessage() : "Recurso no encontrado";
        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                .status(HttpStatus.NOT_FOUND.value())
                .message(details)
                .details(List.of(details))
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    /**
     * Maneja errores de validación del cuerpo de una solicitud WebFlux.
     *
     * @param ex excepción que contiene los campos y mensajes de validación
     * @return respuesta HTTP 400 con el detalle de los campos inválidos
     */
    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationException(WebExchangeBindException ex) {
        List<String> errorDetails = ex.getFieldErrors().stream()
                .map(err -> {
                    String msg = err.getDefaultMessage() != null ? err.getDefaultMessage() : "Valor inválido";
                    return String.format("Campo: %s, Error: %s", err.getField(), msg);
                })
                .toList();
        ErrorResponseDto body = ErrorResponseDto.builder()
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .status(HttpStatus.BAD_REQUEST.value())
                .message("Error de validación en la solicitud")
                .details(errorDetails)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.badRequest().body(body);
    }

    /**
     * Maneja las restricciones en parámetros de la solicitud.
     *
     * @param ex excepción que contiene las restricciones incumplidas
     * @return respuesta HTTP 400 con los detalles de las violaciones
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleContraintViolation(ConstraintViolationException ex) {
        List<String> errorDetails = ex.getConstraintViolations().stream()
                .map(violation -> violation.getMessage())
                .toList();
        ErrorResponseDto body = ErrorResponseDto.builder()
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .status(HttpStatus.BAD_REQUEST.value())
                .message("Error de validación en parámetros de la solicitud")
                .details(errorDetails)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.badRequest().body(body);
    }

    /**
     * Maneja operaciones válidas que no pueden ejecutarse.
     *
     * @param ex excepción que describe el conflicto u operación inválida
     * @return respuesta HTTP 409 con el motivo del conflicto
     */
    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidOperation(InvalidOperationException ex) {
        String details = ex.getMessage() != null ? ex.getMessage() : "Operación inválida";
        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .error(HttpStatus.CONFLICT.getReasonPhrase())
                .status(HttpStatus.CONFLICT.value())
                .message(details)
                .details(List.of(details))
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
    }

    /**
     * Maneja cualquier excepción no controlada por un manejador específico.
     *
     * @param ex excepción no controlada
     * @return respuesta HTTP 500 con un mensaje general
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGenericException(Exception ex) {
        log.error("Error no controlado en el servicio: ", ex);
        ErrorResponseDto errorResponse = ErrorResponseDto.builder()
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .message("Ocurrió un error interno en el servicio")
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

}