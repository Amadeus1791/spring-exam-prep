package com.example.shop.ch2_2.questions.q4_aggregate;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, exam question 4.
 * Slide: "Q4".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        try {
            Integer count = jdbcTemplate.queryForObject(
                    "SELECT COUNT(*) FROM product WHERE brand = ?", Integer.class, "Sony");
            System.out.println("count: " + count);
            Integer max = jdbcTemplate.queryForObject(
                    "SELECT MAX(price) FROM product WHERE brand = ?", Integer.class, "Sony");
            System.out.println("max:   " + max);
        } catch (DataAccessException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        context.close();
    }
}
