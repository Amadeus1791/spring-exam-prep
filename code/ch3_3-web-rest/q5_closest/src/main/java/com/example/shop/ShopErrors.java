package com.example.shop;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ShopErrors {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> runtime() {
        return ResponseEntity.status(409).body("runtime");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> illegal() {
        return ResponseEntity.status(400).body("illegal");
    }
}
