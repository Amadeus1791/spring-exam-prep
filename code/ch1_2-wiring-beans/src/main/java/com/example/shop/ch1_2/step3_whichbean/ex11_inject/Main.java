package com.example.shop.ch1_2.step3_whichbean.ex11_inject;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 3: Which bean?.
 * Slide: "The Java standard: @Inject and @Named".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step3_whichbean.ex11_inject");
        System.out.println("Beans: " + context.containsBean("checkout") + " " + context.containsBean("flatShipping"));
        System.out.println("Total for 20 EUR: " + context.getBean(Checkout.class).total(20) + " EUR");
        context.close();
    }
}
