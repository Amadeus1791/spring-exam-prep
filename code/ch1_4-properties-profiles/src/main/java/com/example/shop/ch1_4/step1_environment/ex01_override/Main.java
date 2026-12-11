package com.example.shop.ch1_4.step1_environment.ex01_override;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Why.
 * Slide: "The file says one thing, the start another".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext first = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("file only:                " + first.getEnvironment().getProperty("shop.name"));
        first.close();

        System.setProperty("shop.name", "TechCorner Test");   // the same as -Dshop.name=...
        AnnotationConfigApplicationContext second = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("file and system property: " + second.getEnvironment().getProperty("shop.name"));
        second.close();
    }
}
