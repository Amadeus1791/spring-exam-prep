package com.example.shop;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Writes a row into the table product (schema.sql). */
@RestController
public class ProductTableController {

    private final JdbcTemplate jdbc;

    public ProductTableController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @PostMapping("/products")
    public int add(@RequestParam String name) {
        return jdbc.update("insert into product values (?, 100)", name);
    }
}
