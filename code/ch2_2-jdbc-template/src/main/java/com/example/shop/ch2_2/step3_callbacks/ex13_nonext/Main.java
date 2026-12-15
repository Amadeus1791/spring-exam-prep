package com.example.shop.ch2_2.step3_callbacks.ex13_nonext;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;

/**
 * Chapter 2.2, Step 3: Callbacks.
 * Slide: "Think first: an extractor that never calls next()".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        ResultSetExtractor<String> firstName = resultSet -> resultSet.getString("name");
        try {
            String name = jdbcTemplate.query("SELECT name FROM product ORDER BY id", firstName);
            System.out.println("name: " + name);
        } catch (DataAccessException e) {
            System.out.println(e.getClass().getSimpleName());
            System.out.println("cause: " + e.getCause().getClass().getSimpleName());
            System.out.println("       " + e.getCause().getMessage().lines().findFirst().orElse(""));
        }
        context.close();
    }
}
