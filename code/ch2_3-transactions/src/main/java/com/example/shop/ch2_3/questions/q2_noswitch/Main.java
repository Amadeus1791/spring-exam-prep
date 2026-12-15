package com.example.shop.ch2_3.questions.q2_noswitch;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, exam question 2.
 * Slide: "Q2".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(QuestionConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        try {
            context.getBean(PurchaseService.class).buy(2);
        } catch (IllegalStateException e) {
            System.out.println("caught");
        }
        int payments = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM payment", Integer.class);
        System.out.println(payments);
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
