package com.example.shop.ch2_3.step3_propagation.ex14_visibility;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, Step 3: Propagation.
 * Slide: "A protected method: Spring 5.3 and Spring 7".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);
        try {
            service.buyProtected(2);       // Main is in the same package
        } catch (IllegalStateException e) {
            System.out.println("buyProtected(2): " + state(jdbcTemplate));
        }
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
