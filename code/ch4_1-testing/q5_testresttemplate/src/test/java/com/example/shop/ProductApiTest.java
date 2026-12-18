package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

@SpringBootTest
class ProductApiTest {

    @Autowired TestRestTemplate rest;

    @Test
    void all() {
        ResponseEntity<String> response =
                rest.getForEntity("/products", String.class);
        System.out.println(response.getStatusCode());
    }
}
