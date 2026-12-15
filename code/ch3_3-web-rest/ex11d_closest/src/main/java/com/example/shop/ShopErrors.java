package com.example.shop;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ShopErrors {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> any(
            RuntimeException e) {
        return ResponseEntity
                .status(HttpStatus.SERVICE_UNAVAILABLE)
                .body("try again later");
    }

    @ExceptionHandler(OutOfStockException.class)
    public ResponseEntity<String> outOfStock(
            OutOfStockException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(e.getMessage());
    }
}
