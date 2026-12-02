package com.helpdesk;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException e){
        Map<String, String> errors = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(error -> {
            errors.put(error.getField(), error.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors);
    }
    /*
    * New concepts
    * @RestControlAdvice - Handles exceptions across REST controllers
    * @ExceptionHandler - Specifies which exception to handle
    * Map - Stores key:value pairs
    * HashMap - An Implementation of a Map
    * forEach() Iterates through a collection
    * -> is a lambda expression
    * badRequest() - Returns 400
    *
    * */
}
