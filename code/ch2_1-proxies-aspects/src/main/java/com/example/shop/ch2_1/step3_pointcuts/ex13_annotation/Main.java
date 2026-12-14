package com.example.shop.ch2_1.step3_pointcuts.ex13_annotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 3: Pointcuts.
 * Slide: "Your own annotation as the pointcut".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        context.getBean(Checkout.class).pay(20);
        context.getBean(Checkout.class).status();
        context.getBean(Stock.class).reserve(2);
        context.close();
    }
}
