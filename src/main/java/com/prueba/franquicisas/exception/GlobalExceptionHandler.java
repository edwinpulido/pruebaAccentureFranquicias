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

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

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