package com.example.shop.ch1_3.step1_scopes.ex04_reverse;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 1: Scopes.
 * Slide: "The other way round: a singleton inside a prototype".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step1_scopes.ex04_reverse");

        Cart first = context.getBean(Cart.class);
        Cart second = context.getBean(Cart.class);
        System.out.println(first.describe());
        System.out.println(second.describe());
        System.out.println("Two carts: " + (first != second));
        context.close();
    }
}
