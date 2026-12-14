package com.example.shop.ch2_1.step3_pointcuts.ex10_dots;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch2_1.step3_pointcuts.ex10_dots.order.OrderService;
import com.example.shop.ch2_1.step3_pointcuts.ex10_dots.order.internal.Audit;

/**
 * Chapter 2.1, Step 3: Pointcuts.
 * Slide: "One dot or two: the package tree".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        context.getBean(Checkout.class).pay(20);
        context.getBean(OrderService.class).place(2);
        context.getBean(Audit.class).record("paid");
        context.close();
    }
}
