package com.example.shop.ch2_2.step2_queries.ex07_exactlyone;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 2: Queries and updates.
 * Slide: "Think first: queryForObject without a row".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        try {
            jdbcTemplate.queryForObject("SELECT name FROM product WHERE id = ?", String.class, 9);
        } catch (DataAccessException e) {
            System.out.println("no row:       " + e.getClass().getSimpleName());
            System.out.println("              " + e.getMessage());
        }
        try {
            jdbcTemplate.queryForObject("SELECT name FROM product WHERE brand = ?", String.class, "Apple");
        } catch (DataAccessException e) {
            System.out.println("two rows:     " + e.getClass().getSimpleName());
            System.out.println("              " + e.getMessage());
        }
        List<String> none = jdbcTemplate.queryForList("SELECT name FROM product WHERE id = ?", String.class, 9);
        System.out.println("queryForList: " + none);
        // MAX over no rows: still one row, its value is null
        Integer max = jdbcTemplate.queryForObject("SELECT MAX(price) FROM product WHERE id = ?", Integer.class, 9);
        System.out.println("MAX, no row:  " + max);
        context.close();
    }
}
