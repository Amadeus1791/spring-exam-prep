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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.transaction.AfterTransaction;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate    // Boot 4 only. Boot 2.5 registers TestRestTemplate by itself
@Transactional
class ServerRollbackTest {

    @Autowired
    TestRestTemplate rest;

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void add() {
        // Act
        ResponseEntity<String> response = rest.postForEntity(
                "/products?name=iPad Air", null, String.class);
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @AfterTransaction
    void afterTransaction() {
        int rows = jdbc.queryForObject(
                "select count(*) from product", Integer.class);
        System.out.println("server, after the test:  " + rows + " rows");
    }
}
