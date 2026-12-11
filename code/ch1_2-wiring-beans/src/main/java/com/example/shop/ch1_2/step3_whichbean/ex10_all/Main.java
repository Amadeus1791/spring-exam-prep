package com.example.shop.ch1_2.step3_whichbean.ex10_all;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 3: Which bean?.
 * Slide: "All of them: List and Map".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step3_whichbean.ex10_all");
        context.getBean(FeeOverview.class).print();
        context.close();
    }
}
