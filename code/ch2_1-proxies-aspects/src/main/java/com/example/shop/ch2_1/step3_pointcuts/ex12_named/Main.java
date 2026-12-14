package com.example.shop.ch2_1.step3_pointcuts.ex12_named;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 3: Pointcuts.
 * Slide: "Name a pointcut, combine, bind an argument".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        checkout.pay(20);
        checkout.cancel("too late");
        checkout.refund(20);
        context.close();
    }
}
