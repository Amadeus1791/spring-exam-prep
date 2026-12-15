package com.example.shop.ch2_2.questions.q10_catch;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, exam question 10.
 * Slide: "Q10".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        add(jdbcTemplate, 5, null);
        add(jdbcTemplate, 1, "Galaxy Book");
        add(jdbcTemplate, 5, "Galaxy Book");
        System.out.println();
        context.close();
    }

    static void add(JdbcTemplate jdbc, int id, String name) {
        try {
            jdbc.update("INSERT INTO product (id, name, brand, price) VALUES (?, ?, 'Samsung', 999)", id, name);
            System.out.print("ok ");
        } catch (DuplicateKeyException e) {
            System.out.print("dup ");
        } catch (DataIntegrityViolationException e) {
            System.out.print("integrity ");
        } catch (DataAccessException e) {
            System.out.print("data ");
        }
    }
}
