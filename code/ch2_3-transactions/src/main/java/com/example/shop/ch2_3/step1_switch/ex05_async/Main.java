package com.example.shop.ch2_3.step1_switch.ex05_async;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * Chapter 2.3, Step 1: Switching transactions on.
 * Slide: "Another thread: @Async". buy() pays in its transaction, the @Async reserve() runs in another thread.
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        PurchaseService service = context.getBean(PurchaseService.class);

        System.out.println("before:  " + state(jdbcTemplate));
        String result = "no exception";
        try {
            service.buy(1);
        } catch (IllegalStateException e) {
            result = e.getMessage();
        }
        // waits until the @Async task is done (setWaitForTasksToCompleteOnShutdown in ShopConfig)
        context.getBean(ThreadPoolTaskExecutor.class).shutdown();
        System.out.println("buy(1):  " + result);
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
