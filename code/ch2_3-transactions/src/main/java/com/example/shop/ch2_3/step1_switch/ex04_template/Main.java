package com.example.shop.ch2_3.step1_switch.ex04_template;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Chapter 2.3, Step 1: Switching transactions on.
 * Slide: "Without the annotation: TransactionTemplate".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);   // no @Transactional
        PlatformTransactionManager manager = context.getBean(PlatformTransactionManager.class);
        var transactionTemplate = new TransactionTemplate(manager);
        System.out.println("before:  " + state(jdbcTemplate));
        try {
            transactionTemplate.executeWithoutResult(status -> service.buy(2));
        } catch (IllegalStateException e) {
            System.out.println("buy(2):  " + e.getMessage());
        }
        System.out.println("after:   " + state(jdbcTemplate));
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
