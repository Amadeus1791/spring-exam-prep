package com.example.shop.ch2_3.step3_propagation.ex10_pool;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.CannotCreateTransactionException;

/**
 * Chapter 2.3, Step 3: Propagation.
 * Slide: "REQUIRES_NEW has a price".
 */
public class Main {

    public static void main(String[] args) {
        run(2);
        run(1);
    }

    static void run(int size) {
        System.out.println("--- pool size " + size);
        System.setProperty("pool.size", String.valueOf(size));
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        try {
            context.getBean(PurchaseService.class).buyNew(1);
            System.out.println("buyNew(1): done");
        } catch (CannotCreateTransactionException e) {
            System.out.println("buyNew(1): " + e.getClass().getSimpleName());
            System.out.println("  cause:   " + e.getCause().getClass().getSimpleName());
        }
        System.out.println("  " + stateAndReset(jdbcTemplate));
        context.close();
    }

    // payments and journal in one line, then both emptied for the next run
    static String stateAndReset(JdbcTemplate jdbcTemplate) {
        List<Integer> payments = jdbcTemplate.queryForList("SELECT amount FROM payment ORDER BY id",
                Integer.class);
        List<String> journal = jdbcTemplate.queryForList("SELECT text FROM journal ORDER BY id",
                String.class);
        jdbcTemplate.update("DELETE FROM payment");
        jdbcTemplate.update("DELETE FROM journal");
        return "payments " + payments + ", journal " + journal;
    }
}
