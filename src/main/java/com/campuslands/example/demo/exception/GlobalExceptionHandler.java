package com.campuslands.example.demo.exception;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDataIntegrity(
            DataIntegrityViolationException ex,
            HttpServletRequest request) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value());

        body.put("path", request.getRequestURI());
        body.put("timestamp", LocalDateTime.now());
        body.put("error", ex.getMessage());
        if (ex.getMostSpecificCause().getMessage().contains("cedula")) {
            body.put("error", "La cédula ya existe");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
        }

        if (ex.getMessage().contains("Duplicate entry") && ex.getMessage().contains("insert into producto")) {
            body.put("error", "REF Ya Existe");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }
        if (ex.getMessage().contains("Duplicate entry") && ex.getMessage().contains("insert into cliente")) {
            body.put("error", "CEDULA Ya Existe");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }

        if (ex.getMessage().contains("not-null property references")) {
            body.put("error", "Ref es Requerido");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }

        body.put("error", "Error de integridad de datos");

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String, Object>> handleBadRequest(
            BadRequestException ex,
            HttpServletRequest request) {

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", HttpStatus.BAD_REQUEST.value());
        body.put("error", ex.getMessage());
        body.put("path", request.getRequestURI());
        body.put("timestamp", LocalDateTime.now());

        if (ex.getMessage().contains("Cédula es Requerida")) {
            body.put("error", "Cédula es Requerida");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
        }
        System.out.println(ex.getMessage());

        return ResponseEntity.badRequest().body(body);
    }

}
