package com.example.shop.ch2_3.step1_switch.ex02b_handproxy;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;

/**
 * Chapter 2.3, Step 1: Switching transactions on.
 * Slide: "The proxy, written by hand: a sketch". No @Transactional, no @EnableTransactionManagement:
 * the proxy is built by hand around the real bean.
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        PurchaseService target = context.getBean(PurchaseService.class);
        PlatformTransactionManager manager = context.getBean(PlatformTransactionManager.class);
        PurchaseService service = new PurchaseServiceProxy(target, manager);
        System.out.println("before:  " + state(jdbcTemplate));
        service.buy(1);
        System.out.println("buy(1):  " + state(jdbcTemplate));
        try {
            service.buy(2);
        } catch (IllegalStateException e) {
            System.out.println("buy(2):  " + e.getMessage());
        }
        System.out.println("after:   " + state(jdbcTemplate));
        System.out.println("class:   " + service.getClass().getSimpleName());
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
