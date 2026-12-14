package com.example.shop.ch2_1.step3_pointcuts.ex11_star;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, Step 3: Pointcuts.
 * Slide: "Think first: what does the star match?".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Checkout checkout = context.getBean(Checkout.class);
        checkout.pay(20);
        checkout.cancel("too late");
        checkout.status();
        context.getBean(Stock.class).reserve(2);
        context.close();
    }
}
