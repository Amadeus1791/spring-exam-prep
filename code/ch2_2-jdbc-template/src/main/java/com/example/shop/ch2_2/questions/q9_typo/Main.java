package com.example.shop.ch2_2.questions.q9_typo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, exam question 9.
 * Slide: "Q9".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        try {
            jdbcTemplate.queryForObject("SELECT COUNT(*) FROM products", Integer.class);
        } catch (DataAccessException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        context.close();
    }
}
