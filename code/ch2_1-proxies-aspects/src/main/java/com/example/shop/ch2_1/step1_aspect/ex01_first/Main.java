package com.example.shop.ch2_1.step1_aspect.ex01_first;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 1: The first aspect.
 * Slides: "Think first: which class is the bean?", the four parts of the first aspect (1 to 4).
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        String receipt = checkout.pay(20);
        System.out.println("main got: " + receipt);
        System.out.println("class: " + checkout.getClass().getSimpleName());
        context.close();
    }
}
