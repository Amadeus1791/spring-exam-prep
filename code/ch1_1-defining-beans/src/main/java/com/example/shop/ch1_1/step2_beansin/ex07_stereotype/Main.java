package com.example.shop.ch1_1.step2_beansin.ex07_stereotype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.1, Step 2: Put beans in.
 * Slide: "Way 2: a stereotype of your own".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_1.step2_beansin.ex07_stereotype");
        System.out.println("wishlist? " + context.containsBean("wishlist"));
        System.out.println("coupon?   " + context.containsBean("coupon"));
        context.close();
    }
}
