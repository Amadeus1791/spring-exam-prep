package com.example.shop;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import org.springframework.transaction.annotation.Transactional;

@SpringJUnitConfig(DbConfig.class)
@Transactional
@Sql("/products.sql")
@TestMethodOrder(OrderAnnotation.class)
class SqlTest {

    @Autowired
    JdbcTemplate jdbc;

    @Test
    @Order(1)
    @Sql("/extra.sql")
    void a() {
        System.out.println("a: " + jdbc.queryForObject("select count(*) from product", Integer.class));
    }

    @Test
    @Order(2)
    void b() {
        System.out.println("b: " + jdbc.queryForObject("select count(*) from product", Integer.class));
    }
}
