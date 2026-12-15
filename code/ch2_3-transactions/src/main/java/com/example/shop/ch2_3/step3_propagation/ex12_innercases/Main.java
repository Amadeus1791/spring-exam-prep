package com.example.shop.ch2_3.step3_propagation.ex12_innercases;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, Step 3: Propagation.
 * Slide: "The inner method fails, the outer catches: four cases".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);
        run("REQUIRED:", () -> service.buyRequired(1), jdbcTemplate);
        run("REQUIRES_NEW:", () -> service.buyNew(1), jdbcTemplate);
        run("NESTED:", () -> service.buyNested(1), jdbcTemplate);
        run("noRollbackFor:", () -> service.buyNoRollback(1), jdbcTemplate);
        context.close();
    }

    // runs one case, prints what main gets, then payments and journal
    static void run(String label, Runnable purchase, JdbcTemplate jdbcTemplate) {
        String result = "no exception";
        try {
            purchase.run();
        } catch (RuntimeException e) {
            result = e.getClass().getSimpleName();
        }
        System.out.printf("%-15s %s, %s%n", label, result, stateAndReset(jdbcTemplate));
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
