package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate    // Boot 4 only. Boot 2.5 registers TestRestTemplate by itself
class ProductApiTest {

    @Autowired
    TestRestTemplate rest;

    @Test
    void found() {
        // Act
        ResponseEntity<Product> response =
                rest.getForEntity("/products/1", Product.class);
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("MacBook Air 13", response.getBody().name());
    }
}
