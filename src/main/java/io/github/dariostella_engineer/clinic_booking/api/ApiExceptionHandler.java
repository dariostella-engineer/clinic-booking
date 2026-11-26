package io.github.dariostella_engineer.clinic_booking.api;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> handleValidation(
                        MethodArgumentNotValidException ex) {

                Map<String, String> errors = new LinkedHashMap<>();
                ex.getBindingResult().getFieldErrors().forEach(error -> errors.putIfAbsent(
                                error.getField(),
                                Objects.requireNonNullElse(error.getDefaultMessage(), "Valore non valido")));

                return ResponseEntity.badRequest().body(Map.of(
                                "message", "Dati non validi",
                                "errors", errors));
        }
}