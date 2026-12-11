package com.example.shop.ch1_1.step1_start.ex03_toolate;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.CartService;

/**
 * Chapter 1.1, Step 1: Start a container.
 * Slide: "Too early, too late".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.register(ShopConfig.class);
        try {
            context.getBean(CartService.class);
        } catch (RuntimeException e) {
            System.out.println("Before refresh: " + e.getClass().getSimpleName());
        }

        context.refresh();
        System.out.println("After refresh: " + context.getBean(CartService.class).total() + " EUR");

        context.close();
        try {
            context.getBean(CartService.class);
        } catch (RuntimeException e) {
            System.out.println("After close: " + e.getClass().getSimpleName());
        }

        try (AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class)) {
            System.out.println("try-with-resources: " + ctx.getBean(CartService.class).total() + " EUR");
        }
    }
}
