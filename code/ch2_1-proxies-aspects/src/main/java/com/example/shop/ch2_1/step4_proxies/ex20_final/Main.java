package com.example.shop.ch2_1.step4_proxies.ex20_final;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 4: Proxies.
 * Slide: "final and private: the subclass cannot override".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        System.out.println("pay:      " + checkout.pay(20));
        System.out.println("payFinal: " + checkout.payFinal(20));
        context.close();
    }
}
