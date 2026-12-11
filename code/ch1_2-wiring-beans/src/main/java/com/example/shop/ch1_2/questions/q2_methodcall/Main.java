package com.example.shop.ch1_2.questions.q2_methodcall;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, exam question Q2.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println(Catalog.created());
        context.close();
    }
}
