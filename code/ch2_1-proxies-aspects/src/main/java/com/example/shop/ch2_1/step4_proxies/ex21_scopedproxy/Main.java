package com.example.shop.ch2_1.step4_proxies.ex21_scopedproxy;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 4: Proxies.
 * Slide: "Fix 3 from 1.3: the scoped proxy is a CGLIB proxy".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext("com.example.shop.ch2_1.step4_proxies.ex21_scopedproxy");

        CheckoutService checkout = context.getBean(CheckoutService.class);
        checkout.buy("MacBook");
        checkout.buy("LG TV");
        System.out.println(checkout.cartClass());
        context.close();
    }
}
