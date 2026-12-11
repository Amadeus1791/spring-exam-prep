package com.example.shop.ch1_1.step2_beansin.ex04_beanmethod;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.CartService;

/**
 * Chapter 1.1, Step 2: Put beans in.
 * Slides: "Way 1: @Configuration and @Bean", "By type and by name".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);

        CartService cartService = context.getBean(CartService.class);
        cartService.add("USB-C cable 1 m");
        cartService.add("Mini HDMI cable");
        System.out.println("Total: " + cartService.total() + " EUR");

        Object byName = context.getBean("cartService");
        System.out.println("By name, the same object: " + (byName == cartService));
        System.out.println("Asked again, the same object: " + (context.getBean(CartService.class) == cartService));

        context.close();
    }
}
