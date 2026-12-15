package com.example.shop.ch2_3.step3_propagation.ex11_rollbackonly;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.UnexpectedRollbackException;

/**
 * Chapter 2.3, Step 3: Propagation.
 * Slide: "Think first: the inner method fails, the outer catches".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        PurchaseService service = context.getBean(PurchaseService.class);
        try {
            service.buyWithNote(1);
            System.out.println("buyWithNote(1): returned normally");
        } catch (UnexpectedRollbackException e) {
            System.out.println("main got: " + e.getClass().getSimpleName());
            System.out.println("  " + e.getMessage());
        }
        System.out.println("after:    " + state(jdbcTemplate));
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
