package com.example.shop.ch2_3.step1_switch.ex03_mistakes;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.3, Step 1: Switching transactions on.
 * Slide: "Think first: two missing pieces".
 */
public class Main {

    public static void main(String[] args) {
        run("--- no @EnableTransactionManagement", NoSwitchConfig.class);
        run("--- no transaction manager", NoManagerConfig.class);
    }

    static void run(String label, Class<?> config) {
        System.out.println(label);
        var context = new AnnotationConfigApplicationContext(config);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        try {
            context.getBean(PurchaseService.class).buy(2);
        } catch (IllegalStateException e) {
            System.out.println("buy(2):  " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("buy(2):  " + e.getClass().getSimpleName());
            System.out.println("         " + e.getMessage());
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
