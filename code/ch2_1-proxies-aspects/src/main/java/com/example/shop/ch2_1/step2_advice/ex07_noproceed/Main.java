package com.example.shop.ch2_1.step2_advice.ex07_noproceed;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 2: Advice.
 * Slide: "Think first: @Around without proceed()".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        System.out.println("main got: " + checkout.pay(20));
        context.close();
    }
}
