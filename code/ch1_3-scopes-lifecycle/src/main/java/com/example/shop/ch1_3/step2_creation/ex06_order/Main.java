package com.example.shop.ch1_3.step2_creation.ex06_order;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 2: Creation.
 * Slides: "The order: dependencies first", "At close(): the reverse order".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("start");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(OrderConfig.class);
        System.out.println("close");
        context.close();
    }
}
