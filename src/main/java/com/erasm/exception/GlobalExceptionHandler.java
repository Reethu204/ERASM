package com.erasm.exception;

import java.time.LocalDateTime;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handleNotFound(
            ResourceNotFoundException ex){

        Map<String,Object> response=new LinkedHashMap<>();

        response.put("timestamp",LocalDateTime.now());
        response.put("status",404);
        response.put("message",ex.getMessage());

        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Map<String,Object>> handleDuplicate(
            DuplicateResourceException ex){

        Map<String,Object> response=new LinkedHashMap<>();

        response.put("timestamp",LocalDateTime.now());
        response.put("status",409);
        response.put("message",ex.getMessage());

        return new ResponseEntity<>(response,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Map<String,Object>> handleBadRequest(
            BadRequestException ex){

        Map<String,Object> response=new LinkedHashMap<>();

        response.put("timestamp",LocalDateTime.now());
        response.put("status",400);
        response.put("message",ex.getMessage());

        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,Object>> handleException(
            Exception ex){

        Map<String,Object> response=new LinkedHashMap<>();

        response.put("timestamp",LocalDateTime.now());
        response.put("status",500);
        response.put("message",ex.getMessage());

        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> handleValidation(
            MethodArgumentNotValidException ex){

        Map<String,Object> response = new LinkedHashMap<>();

        Map<String,String> errors = new LinkedHashMap<>();

        ex.getBindingResult()
          .getFieldErrors()
          .forEach(error -> {
              errors.put(
                  error.getField(),
                  error.getDefaultMessage()
              );
          });


        response.put("timestamp", LocalDateTime.now());
        response.put("status", 400);
        response.put("errors", errors);


        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST
        );
    }

}