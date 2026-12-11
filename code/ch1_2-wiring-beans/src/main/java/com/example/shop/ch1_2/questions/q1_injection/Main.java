package com.example.shop.ch1_2.questions.q1_injection;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, exam question Q1.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.shop.ch1_2.questions.q1_injection");
        System.out.println(context.getBean(Checkout.class).show());
        context.close();
    }
}
