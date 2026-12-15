package com.example.shop.ch2_2.step4_exceptions.ex14_duplicate;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 4: Exceptions.
 * Slide: "Think first: the same id twice".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        try {
            jdbcTemplate.update("INSERT INTO product"
                    + " (id, name, brand, price)"
                    + " VALUES (?, ?, ?, ?)",
                    1, "Samsung QLED TV 65", "Samsung", 1499);
        } catch (DataAccessException e) {
            System.out.println("caught:     " + e.getClass().getSimpleName());
            System.out.println("integrity?  " + (e instanceof DataIntegrityViolationException));
            System.out.println("cause:      " + e.getCause().getClass().getSimpleName());
        }
        context.close();
    }
}
