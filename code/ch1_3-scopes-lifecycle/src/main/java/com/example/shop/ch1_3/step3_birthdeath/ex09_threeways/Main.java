package com.example.shop.ch1_3.step3_birthdeath.ex09_threeways;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 3: Birth and death.
 * Slide: "All three ways in one bean: the order".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("start");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(CacheConfig.class);
        System.out.println("close");
        context.close();
    }
}
