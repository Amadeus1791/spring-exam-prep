package com.example.shop.ch2_1.step2_advice.ex04_returning;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 2: Advice.
 * Slide: "@AfterReturning: after a normal return", "@AfterThrowing: after an exception".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        checkout.pay(20);
        try {
            checkout.pay(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("main caught: " + e.getMessage());
        }
        context.close();
    }
}
