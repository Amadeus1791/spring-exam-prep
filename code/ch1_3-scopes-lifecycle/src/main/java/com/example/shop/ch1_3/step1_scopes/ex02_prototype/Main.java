package com.example.shop.ch1_3.step1_scopes.ex02_prototype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 1: Scopes.
 * Slide: "Prototype: a new object for every request".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step1_scopes.ex02_prototype");

        Cart annasCart = context.getBean(Cart.class);
        annasCart.add("Mini HDMI cable");
        System.out.println("Anna's cart: " + annasCart.items());

        Cart bensCart = context.getBean(Cart.class);
        System.out.println("Ben's cart:  " + bensCart.items());
        System.out.println("Same cart:          " + (annasCart == bensCart));
        System.out.println("Same PriceService:  " + (annasCart.priceService() == bensCart.priceService()));
        context.close();
    }
}
