package com.example.shop.ch2_1.step4_proxies.ex19_selffix;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 4: Proxies.
 * Slide: "Answer B: this is not the proxy".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        context.getBean(Checkout.class).placeOrder(20);
        context.close();
    }
}
