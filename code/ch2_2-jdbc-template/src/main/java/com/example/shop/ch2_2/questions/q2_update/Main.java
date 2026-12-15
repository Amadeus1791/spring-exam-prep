package com.example.shop.ch2_2.questions.q2_update;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, exam question 2.
 * Slide: "Q2".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        int n = jdbcTemplate.update("UPDATE product SET price = price + 10 WHERE brand = ?", "Apple");
        System.out.println(n);
        context.close();
    }
}
