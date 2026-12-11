package com.example.shop.ch1_2.step3_whichbean.ex08_qualifier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 3: Which bean?.
 * Slide: "@Qualifier: exactly this bean".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step3_whichbean.ex08_qualifier");
        CheckoutService checkout = context.getBean(CheckoutService.class);
        System.out.println("Total for 20 EUR: " + checkout.total(20) + " EUR");

        context.close();
    }
}
