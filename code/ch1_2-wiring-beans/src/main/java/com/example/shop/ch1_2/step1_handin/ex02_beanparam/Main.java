package com.example.shop.ch1_2.step1_handin.ex02_beanparam;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 1: Hand beans in.
 * Slide: "Way 2: a parameter of the @Bean method".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        CheckoutService checkout = context.getBean(CheckoutService.class);
        System.out.println("Total for 20 EUR: " + checkout.total(20) + " EUR");
        context.close();
    }
}
