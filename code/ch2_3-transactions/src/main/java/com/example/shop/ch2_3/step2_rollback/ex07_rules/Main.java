package com.example.shop.ch2_3.step2_rollback.ex07_rules;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, Step 2: Rollback rules.
 * Slide: "rollbackFor, noRollbackFor, caught inside".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);
        try {
            service.buyRollbackFor(2);
        } catch (SoldOutException e) {
            System.out.println("rollbackFor:      " + e.getClass().getSimpleName());
        }
        System.out.println("         " + state(jdbcTemplate));
        try {
            service.buyNoRollbackFor(2);
        } catch (IllegalStateException e) {
            System.out.println("noRollbackFor:    " + e.getClass().getSimpleName());
        }
        System.out.println("         " + state(jdbcTemplate));
        jdbcTemplate.update("DELETE FROM payment");
        service.buyCaught(2);
        System.out.println("caught:           no exception");
        System.out.println("         " + state(jdbcTemplate));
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
