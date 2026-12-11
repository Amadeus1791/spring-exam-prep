package com.example.shop.ch1_3.step2_creation.ex05_lazy;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 2: Creation.
 * Slide: "Eager, lazy, prototype".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("1. start the container");
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step2_creation.ex05_lazy");
        System.out.println("2. container started");
        context.getBean(ReportBuilder.class);
        System.out.println("3. ReportBuilder fetched");
        context.getBean(Cart.class);
        System.out.println("4. Cart fetched");
        context.close();
    }
}
