package com.example.shop.ch2_1.step4_proxies.ex18_self;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 4: Proxies.
 * Slide: "Think first: a method calls its neighbour".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        System.out.println("--- main calls pay");
        checkout.pay(20);
        System.out.println("--- main calls placeOrder");
        checkout.placeOrder(20);
        context.close();
    }
}
