package com.example.shop.ch2_2.step4_exceptions.ex15_errors;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 4: Exceptions.
 * Slide: "Which exception for which mistake".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        String insert = "INSERT INTO product (id, name, brand, price) VALUES (?, ?, ?, ?)";
        run("typo in the table",
                () -> jdbcTemplate.queryForObject("SELECT COUNT(*) FROM products", Integer.class));
        run("name is null", () -> jdbcTemplate.update(insert, 5, null, "Samsung", 1499));
        run("id 1 again", () -> jdbcTemplate.update(insert, 1, "Galaxy Book", "Samsung", 999));
        run("no row",
                () -> jdbcTemplate.queryForObject("SELECT name FROM product WHERE id = ?", String.class, 9));
        context.close();
    }

    static void run(String label, Runnable call) {
        try {
            call.run();
            System.out.println(label + ": ok");
        } catch (DataAccessException e) {
            String cause = e.getCause() == null ? "no cause" : e.getCause().getClass().getSimpleName();
            System.out.printf("%-18s %-38s %s%n", label + ":", e.getClass().getSimpleName(), cause);
        }
    }
}
