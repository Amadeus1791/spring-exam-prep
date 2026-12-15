package com.example.shop.ch2_2.step2_queries.ex05_shapes;

import java.util.List;
import java.util.Map;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 2: Queries and updates.
 * Slide: "One value, one row, many rows".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // one value
        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM product", Integer.class);
        String name = jdbcTemplate.queryForObject("SELECT name FROM product WHERE id = ?", String.class, 3);
        // one row as a map
        Map<String, Object> row = jdbcTemplate.queryForMap("SELECT * FROM product WHERE id = ?", 2);
        // many values, many rows as maps
        List<String> brands = jdbcTemplate.queryForList(
                "SELECT DISTINCT brand FROM product ORDER BY brand", String.class);
        List<Map<String, Object>> apple = jdbcTemplate.queryForList(
                "SELECT name, price FROM product WHERE brand = ? ORDER BY id", "Apple");

        System.out.println("count:        " + count);
        System.out.println("name of 3:    " + name);
        System.out.println("row 2:        " + row);
        System.out.println("name, NAME:   " + row.get("name") + " / " + row.get("NAME"));
        System.out.println("brands:       " + brands);
        System.out.println("apple:        " + apple);
        context.close();
    }
}
