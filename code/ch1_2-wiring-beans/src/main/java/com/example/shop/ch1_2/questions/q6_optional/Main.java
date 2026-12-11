package com.example.shop.ch1_2.questions.q6_optional;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, exam question Q6.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.shop.ch1_2.questions.q6_optional");
        System.out.println("started");
        System.out.println(context.getBean(Checkout.class).total(30));
        context.close();
    }
}
