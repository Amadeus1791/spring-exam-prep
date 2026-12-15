package com.example.shop.ch2_2.step3_callbacks.ex10_handler;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowCallbackHandler;

/**
 * Chapter 2.2, Step 3: Callbacks.
 * Slide: "RowCallbackHandler: once per row, returns nothing".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // called once per row, returns nothing: the work happens inside
        RowCallbackHandler printer = resultSet -> System.out.println(
                "  " + resultSet.getString("name") + ": " + resultSet.getInt("price") + " EUR");
        System.out.println("price list:");
        jdbcTemplate.query("SELECT name, price FROM product ORDER BY price", printer);
        context.close();
    }
}
