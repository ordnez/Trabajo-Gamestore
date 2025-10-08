package com.gamestore.advice;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import com.gamestore.gamestoreApi.exceptions.ResourceNotFoundException;

@ControllerAdvice // 1.le dice a spring que esta clase es un manejador de excepciones global
public class GlobalExceptionHandler {

    // 2. Este metodo se ejecutara CADA VEZ que se lance una ResourceNotFountException
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Object> handleResourceNotFoundException(
        ResourceNotFoundException ex, WebRequest request){

            // 3. creamos un cuerpo de la respuesta JSON limpio y ordenado.
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("timestamp", LocalDateTime.now());
            body.put("status", HttpStatus.NOT_FOUND.value());
            body.put("error", "Not Found");
            body.put("message", ex.getMessage());
            body.put("path", request.getDescription(false).replace("uri=", ""));

            // 4. devolvemos el json con el codigo de estado 404 no encontrado
            return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
        }
    
}