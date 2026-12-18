package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.test.context.transaction.AfterTransaction;
import org.springframework.test.context.transaction.BeforeTransaction;
import org.springframework.transaction.annotation.Transactional;

@SpringJUnitConfig(DbConfig.class)
@Sql("/products.sql")
@Transactional
class AroundTest {

    @Autowired
    JdbcTemplate jdbc;

    @BeforeTransaction
    void beforeTransaction() {
        print("@BeforeTransaction");
    }

    @BeforeEach
    void beforeEach() {
        print("@BeforeEach");
    }

    @Test
    void twoRows() {
        // Act
        int rows = count();
        // Assert
        print("@Test");
        assertEquals(2, rows);
    }

    @AfterEach
    void afterEach() {
        print("@AfterEach");
    }

    @AfterTransaction
    void afterTransaction() {
        print("@AfterTransaction");
    }

    int count() {
        return jdbc.queryForObject("select count(*) from product", Integer.class);
    }

    void print(String step) {
        System.out.println(step + " rows: " + count());
    }
}
