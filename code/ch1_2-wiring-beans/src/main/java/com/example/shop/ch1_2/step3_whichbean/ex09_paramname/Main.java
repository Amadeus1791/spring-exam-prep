package com.example.shop.ch1_2.step3_whichbean.ex09_paramname;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 3: Which bean?.
 * Slide: "The parameter name as a fallback".
 */
public class Main {

    public static void main(String[] args) {
        try {
            AnnotationConfigApplicationContext context =
                    new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step3_whichbean.ex09_paramname");
            CheckoutService checkout = context.getBean(CheckoutService.class);
            System.out.println("Total for 20 EUR: " + checkout.total(20) + " EUR");
            context.close();
        } catch (RuntimeException e) {
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            System.out.println("Start fails: " + root.getClass().getSimpleName());
        }
    }
}
