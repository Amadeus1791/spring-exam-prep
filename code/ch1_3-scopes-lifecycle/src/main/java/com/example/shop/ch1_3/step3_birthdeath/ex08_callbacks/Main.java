package com.example.shop.ch1_3.step3_birthdeath.ex08_callbacks;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 3: Birth and death.
 * Slide: "Way 1: @PostConstruct and @PreDestroy".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("1. start");
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step3_birthdeath.ex08_callbacks");
        System.out.println("2. work");
        System.out.println("3. close");
        context.close();
        System.out.println("4. closed");
    }
}
