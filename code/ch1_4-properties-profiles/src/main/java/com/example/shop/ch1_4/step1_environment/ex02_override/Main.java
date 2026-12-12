package com.example.shop.ch1_4.step1_environment.ex02_override;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 1: The Environment.
 * Slide: "The first source wins: the start command beats the file".
 */
public class Main {

    public static void main(String[] args) {
        var first = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("file only:                " + first.getEnvironment().getProperty("shop.name"));
        first.close();

        System.setProperty("shop.name", "TechCorner Test");   // the same as -Dshop.name=...
        var second = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("file and system property: " + second.getEnvironment().getProperty("shop.name"));
        second.close();
    }
}
