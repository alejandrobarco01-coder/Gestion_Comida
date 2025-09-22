package co.empresa.gestionservice.delivery.rest;

import co.empresa.gestionservice.delivery.exceptions.NoEncontradoException;
import co.empresa.gestionservice.delivery.exceptions.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@org.springframework.web.bind.annotation.RestControllerAdvice
public class RestControllerAdvice {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Map<String,Object>> handleValidationException(ValidationException ex) {
        Map<String,Object> response = new HashMap<>();
        response.put("error", "Error de validacion");
        response.put("errores", ex.getResult().getFieldErrors());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(NoEncontradoException.class)
    public ResponseEntity<Map<String,Object>> handleNoEncontradoException(NoEncontradoException ex) {
        Map<String,Object> response = new HashMap<>();
        response.put("error", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
