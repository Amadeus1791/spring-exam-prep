package com.example.shop.ch2_1.step2_advice.ex06_around;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 2: Advice.
 * Slide: "@Around: change arguments and result".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        System.out.println("main got: " + checkout.pay(20));
        System.out.println("main got: " + checkout.pay(5000));
        context.close();
    }
}
