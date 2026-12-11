package com.example.shop.ch1_3.step4_postprocessors.ex15_wholelife;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "The whole life of a bean, in one run".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("--- start");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(LifeConfig.class);
        System.out.println("--- in use");
        System.out.println("--- close");
        context.close();
    }
}
