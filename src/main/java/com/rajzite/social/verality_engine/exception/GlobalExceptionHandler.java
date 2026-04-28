package com.rajzite.social.verality_engine.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handle(RuntimeException ex) {

        if (ex.getMessage().contains("429")) {
            return ResponseEntity.status(429).body(ex.getMessage());
        }

        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}
