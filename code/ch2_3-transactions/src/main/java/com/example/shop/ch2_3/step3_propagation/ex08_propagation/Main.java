package com.example.shop.ch2_3.step3_propagation.ex08_propagation;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.IllegalTransactionStateException;

/**
 * Chapter 2.3, Step 3: Propagation.
 * Slide: "REQUIRED, REQUIRES_NEW, MANDATORY".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);
        Journal journal = context.getBean(Journal.class);
        try {
            service.buyRequired(2);
        } catch (IllegalStateException e) {
            System.out.println("REQUIRED:      " + stateAndReset(jdbcTemplate));
        }
        try {
            service.buyNew(2);
        } catch (IllegalStateException e) {
            System.out.println("REQUIRES_NEW:  " + stateAndReset(jdbcTemplate));
        }
        try {
            journal.writeMandatory("from main");   // no transaction running
        } catch (IllegalTransactionStateException e) {
            System.out.println("MANDATORY, from main: " + e.getClass().getSimpleName());
            System.out.println("  " + e.getMessage());
        }
        service.buyMandatory(1);
        System.out.println("MANDATORY, in buy(1): " + stateAndReset(jdbcTemplate));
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
