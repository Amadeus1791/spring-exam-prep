package com.example.shop.ch2_2.step2_queries.ex06_update;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 2: Queries and updates.
 * Slide: "update and batchUpdate: they count rows".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        int inserted = jdbcTemplate.update(
                "INSERT INTO product (id, name, brand, price) VALUES (?, ?, ?, ?)",
                5, "Samsung QLED TV 65", "Samsung", 1499);
        int updated = jdbcTemplate.update("UPDATE product SET price = price - 100 WHERE brand = ?", "Apple");
        int deleted = jdbcTemplate.update("DELETE FROM product WHERE brand = ?", "Sony");
        // the same statement, once per array of values
        int[] counts = jdbcTemplate.batchUpdate("UPDATE product SET price = price + 50 WHERE brand = ?",
                List.of(new Object[] {"Apple"}, new Object[] {"Sony"}, new Object[] {"LG"}));

        System.out.println("inserted: " + inserted);
        System.out.println("updated:  " + updated);
        System.out.println("deleted:  " + deleted);
        System.out.println("batch:    " + Arrays.toString(counts));
        context.close();
    }
}
