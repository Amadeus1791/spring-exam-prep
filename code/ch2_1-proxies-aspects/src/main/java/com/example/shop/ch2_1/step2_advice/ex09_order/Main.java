package com.example.shop.ch2_1.step2_advice.ex09_order;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 2: Advice.
 * Slide: "Two aspects, one method: @Order".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        context.getBean(Checkout.class).pay(20);
        context.close();
    }
}
