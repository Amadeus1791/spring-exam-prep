package com.example.shop.ch1_1.questions.q1_startstop;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.CartService;

/**
 * Chapter 1.1, exam question Q1.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        // B: the constructor with classes refreshes by itself
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("B active after constructor: " + ctx.isActive());
        // D: a second refresh
        try {
            ctx.refresh();
            System.out.println("D second refresh: ok");
        } catch (RuntimeException e) {
            System.out.println("D second refresh: " + e.getClass().getSimpleName());
        }
        ctx.close();
        // C: getBean after close
        try {
            ctx.getBean(CartService.class);
        } catch (RuntimeException e) {
            System.out.println("C after close: " + e.getClass().getSimpleName());
        }
        // A: getBean before refresh
        AnnotationConfigApplicationContext empty = new AnnotationConfigApplicationContext();
        empty.register(ShopConfig.class);
        try {
            System.out.println("A before refresh: " + empty.getBean(CartService.class));
        } catch (RuntimeException e) {
            System.out.println("A before refresh: " + e.getClass().getSimpleName());
        }
        // E: register after refresh
        AnnotationConfigApplicationContext late = new AnnotationConfigApplicationContext();
        late.refresh();
        late.register(ShopConfig.class);
        System.out.println("E registered after refresh, cartService? " + late.containsBean("cartService"));
        late.close();
    }
}
