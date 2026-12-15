package com.example.shop.ch2_3.step3_propagation.ex13_self;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, Step 3: Propagation.
 * Slide: "Think first: a call to this".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);
        try {
            service.buy(2);                // through the proxy
        } catch (IllegalStateException e) {
            System.out.println("buy(2), from outside:    " + state(jdbcTemplate));
        }
        try {
            service.buyBoth(1, 2);         // buyBoth calls this.buy(...)
        } catch (IllegalStateException e) {
            System.out.println("buyBoth(1, 2), self-call: " + state(jdbcTemplate));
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
