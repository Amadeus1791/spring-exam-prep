package com.example.shop.ch2_3.questions.q5_requiresnew;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, exam question 5.
 * Slide: "Q5".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        try {
            context.getBean(PurchaseService.class).buyNew(2);
        } catch (IllegalStateException e) {
            System.out.println("caught");
        }
        int payments = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM payment", Integer.class);
        int lines = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM journal", Integer.class);
        System.out.println(payments + " and " + lines);
        context.close();
    }

    // payments and stock in one line
    static String state(JdbcTemplate jdbcTemplate) {
        List<Integer> payments = jdbcTemplate.queryForList("SELECT amount FROM payment ORDER BY id",
                Integer.class);
        List<Integer> stock = jdbcTemplate.queryForList("SELECT stock FROM product ORDER BY id",
                Integer.class);
        return "payments " + payments + ", stock " + stock;
    }
}
