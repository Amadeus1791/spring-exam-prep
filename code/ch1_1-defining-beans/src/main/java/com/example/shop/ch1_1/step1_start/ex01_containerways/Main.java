package com.example.shop.ch1_1.step1_start.ex01_containerways;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.CartService;
import com.example.shop.ch1_1.step1_start.ex01_containerways.scan.PriceService;

/**
 * Chapter 1.1, Step 1: Start a container.
 * Slide: "Ways A, B and C in code".
 */
public class Main {

    public static void main(String[] args) {
        // A: with a configuration class
        AnnotationConfigApplicationContext a = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("A, class:   " + a.getBean(CartService.class).total() + " EUR");
        a.close();

        // B: with a package: scans it, no configuration class needed
        AnnotationConfigApplicationContext b = new AnnotationConfigApplicationContext(
                "com.example.shop.ch1_1.step1_start.ex01_containerways.scan");
        System.out.println("B, package: " + b.getBean(PriceService.class).getClass().getSimpleName());
        b.close();

        // C: empty, then register and refresh
        AnnotationConfigApplicationContext c = new AnnotationConfigApplicationContext();
        c.register(ShopConfig.class);
        c.refresh();
        System.out.println("C, step by step: " + c.getBean(CartService.class).total() + " EUR");
        c.close();
    }
}
