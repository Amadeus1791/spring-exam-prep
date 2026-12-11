package com.example.shop.ch1_4.step2_value.ex03_value;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 2: @Value.
 * Slide: "@Value in a constructor".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println(context.getBean(Checkout.class).describe());
        context.close();
    }
}
