package com.example.shop.ch1_3.step1_scopes.ex03_trap;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 1: Scopes.
 * Slides: "Think first: a prototype inside a singleton", "Overview: three fixes" and the three fix slides.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step1_scopes.ex03_trap");

        CheckoutService checkout = context.getBean(CheckoutService.class);
        checkout.newCart().add("MacBook Air 13");
        System.out.println("CheckoutService, Ben's cart:  " + checkout.newCart().items());

        ProviderCheckout provider = context.getBean(ProviderCheckout.class);
        provider.newCart().add("MacBook Air 13");
        System.out.println("ProviderCheckout, Ben's cart: " + provider.newCart().items());

        LookupCheckout lookup = context.getBean(LookupCheckout.class);
        lookup.newCart().add("MacBook Air 13");
        System.out.println("LookupCheckout, Ben's cart:   " + lookup.newCart().items());

        ProxyCheckout proxy = context.getBean(ProxyCheckout.class);
        proxy.newCart().add("MacBook Air 13");
        System.out.println("ProxyCheckout, Ben's cart:    " + proxy.newCart().items());
        ProxyCart annasCart = proxy.newCart();
        annasCart.add("MacBook Air 13");
        System.out.println("ProxyCheckout, Anna's cart:   " + annasCart.items());
        context.close();
    }
}
