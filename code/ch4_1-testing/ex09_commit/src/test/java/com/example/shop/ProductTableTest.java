package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(DbConfig.class)
@Sql("/products.sql")
@Transactional
@TestMethodOrder(OrderAnnotation.class)
class ProductTableTest {

    @Autowired JdbcTemplate jdbc;

    @Test @Order(1)
    @Commit
    void first() {
        // Act
        int rows = jdbc.queryForObject(
                "select count(*) from product", Integer.class);
        // Assert
        assertEquals(2, rows);
    }

    @Test @Order(2)
    void second() {
        // Act
        int rows = jdbc.queryForObject(
                "select count(*) from product", Integer.class);
        // Assert
        assertEquals(2, rows);
    }
}
