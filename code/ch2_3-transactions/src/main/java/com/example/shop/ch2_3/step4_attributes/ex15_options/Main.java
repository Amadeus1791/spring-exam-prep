package com.example.shop.ch2_3.step4_attributes.ex15_options;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.TransactionTimedOutException;

/**
 * Chapter 2.3, Step 4: Attributes.
 * Slide: "readOnly, timeout, class and method".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        StockService service = context.getBean(StockService.class);
        System.out.println("find() read-only:   " + service.find());
        System.out.println("save() read-only:   " + service.save());
        int rows = service.clearStock();
        System.out.println("clearStock() rows:  " + rows + ", then " + state(jdbcTemplate));
        try {
            service.slowClear();
        } catch (TransactionTimedOutException e) {
            System.out.println("slowClear():        " + e.getClass().getSimpleName());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("after:              " + state(jdbcTemplate));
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
