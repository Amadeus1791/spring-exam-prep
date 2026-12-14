package com.example.shop.ch2_1.questions.q9_scoped;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, exam question Q9.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch2_1.questions.q9_scoped");
        Shop shop = context.getBean(Shop.class);
        shop.visit();
        System.out.println(shop.visit());
        context.close();
    }
}
