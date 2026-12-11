package com.example.shop.ch1_3.questions.q2_trap;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, exam question Q2.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.questions.q2_trap");
        Checkout checkout = ctx.getBean(Checkout.class);
        System.out.println((checkout.cart() == checkout.cart()) + " "
                + (checkout.cart() == ctx.getBean(Cart.class)));
        ctx.close();
    }
}
