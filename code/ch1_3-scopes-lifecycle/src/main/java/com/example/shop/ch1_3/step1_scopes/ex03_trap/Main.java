package com.example.shop.ch1_3.step1_scopes.ex03_trap;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 1: Scopes.
 * Slides: "Think first: a prototype inside a singleton", "Two fixes: ask the container every time".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step1_scopes.ex03_trap");

        CheckoutService checkout = context.getBean(CheckoutService.class);
        checkout.newCart().add("Mini HDMI cable");
        System.out.println("CheckoutService, Ben's cart:  " + checkout.newCart().items());

        ProviderCheckout provider = context.getBean(ProviderCheckout.class);
        provider.newCart().add("Mini HDMI cable");
        System.out.println("ProviderCheckout, Ben's cart: " + provider.newCart().items());

        LookupCheckout lookup = context.getBean(LookupCheckout.class);
        lookup.newCart().add("Mini HDMI cable");
        System.out.println("LookupCheckout, Ben's cart:   " + lookup.newCart().items());
        context.close();
    }
}
