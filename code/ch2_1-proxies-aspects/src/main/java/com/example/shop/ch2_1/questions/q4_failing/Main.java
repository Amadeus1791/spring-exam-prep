package com.example.shop.ch2_1.questions.q4_failing;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, exam question Q4.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        try {
            context.getBean(Checkout.class).pay(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("E");
        }
        context.close();
    }
}
