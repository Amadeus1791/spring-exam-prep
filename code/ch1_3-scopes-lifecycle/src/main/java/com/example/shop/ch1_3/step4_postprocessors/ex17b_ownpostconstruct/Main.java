package com.example.shop.ch1_3.step4_postprocessors.ex17b_ownpostconstruct;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "Your own @PostConstruct: how CommonAnnotationBeanPostProcessor works".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("start");
        var context = new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step4_postprocessors.ex17b_ownpostconstruct");
        System.out.println("ready");
        context.close();
    }
}
