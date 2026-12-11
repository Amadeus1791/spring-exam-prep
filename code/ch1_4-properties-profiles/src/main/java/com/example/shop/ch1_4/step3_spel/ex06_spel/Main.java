package com.example.shop.ch1_4.step3_spel.ex06_spel;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 3: SpEL.
 * Slide: "SpEL: six expressions, one run".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        context.getBean(Report.class).print();
        context.close();
    }
}
