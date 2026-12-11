package com.example.shop.ch1_3.questions.q3_creation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, exam question Q3.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.questions.q3_creation");
        System.out.println("started");
        ctx.close();
    }
}
