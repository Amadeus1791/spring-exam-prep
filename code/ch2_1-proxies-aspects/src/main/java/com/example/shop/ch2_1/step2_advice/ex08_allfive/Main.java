package com.example.shop.ch2_1.step2_advice.ex08_allfive;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 2: Advice.
 * Slide: "All five on one method: the order".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        System.out.println("pay(20):");
        checkout.pay(20);
        System.out.println("pay(-5):");
        try {
            checkout.pay(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("main caught the exception");
        }
        context.close();
    }
}
