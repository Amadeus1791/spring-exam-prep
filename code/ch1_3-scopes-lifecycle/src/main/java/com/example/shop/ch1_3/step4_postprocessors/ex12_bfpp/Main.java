package com.example.shop.ch1_3.step4_postprocessors.ex12_bfpp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "BeanFactoryPostProcessor: change the recipe".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step4_postprocessors.ex12_bfpp");
        Cart first = context.getBean(Cart.class);
        Cart second = context.getBean(Cart.class);
        System.out.println("Same cart twice: " + (first == second));
        context.close();
    }
}
