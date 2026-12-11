package com.example.shop.ch1_4.step2_value.ex08_timing;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 2: @Value.
 * Slide: "When the values arrive".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.register(ShopConfig.class);
        System.out.println("before refresh: " + context.getEnvironment().getProperty("shop.name"));
        context.refresh();
        System.out.println("after refresh:  " + context.getEnvironment().getProperty("shop.name"));
        context.close();
    }
}
