package com.example.shop.ch1_1.questions.q3_scan.shop;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.1, exam question Q3.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class);
        for (String name : ctx.getBeanDefinitionNames()) {
            if (!name.startsWith("org.springframework")) {
                System.out.println(name);
            }
        }
        ctx.close();
    }
}
