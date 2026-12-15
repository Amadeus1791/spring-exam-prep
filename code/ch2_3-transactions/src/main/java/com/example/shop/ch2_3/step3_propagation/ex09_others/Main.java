package com.example.shop.ch2_3.step3_propagation.ex09_others;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, Step 3: Propagation.
 * Slide: "SUPPORTS, NOT_SUPPORTED, NEVER".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);
        Journal journal = context.getBean(Journal.class);
        journal.writeSupports("from main");
        try {
            service.buySupports(2);
        } catch (RuntimeException e) {
            report("SUPPORTS", e, jdbcTemplate);
        }
        journal.writeNotSupported("from main");
        try {
            service.buyNotSupported(2);
        } catch (RuntimeException e) {
            report("NOT_SUPPORTED", e, jdbcTemplate);
        }
        journal.writeNever("from main");
        try {
            service.buyNever(2);
        } catch (RuntimeException e) {
            report("NEVER", e, jdbcTemplate);
        }
        context.close();
    }

    // what buy(2) threw, then payments and journal
    static void report(String label, RuntimeException e, JdbcTemplate jdbcTemplate) {
        String what = e.getMessage();
        if (!(e instanceof IllegalStateException)) {
            what = e.getClass().getSimpleName();
        }
        System.out.printf("%-15s buy(2): %s%n", label, what);
        System.out.printf("%-15s %s%n", "", stateAndReset(jdbcTemplate));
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
