package com.example.shop.ch2_1.questions.q2_switch;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, exam question Q2.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        context.getBean(Checkout.class).pay(20);
        context.close();
    }
}
