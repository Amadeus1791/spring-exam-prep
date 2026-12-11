package com.example.shop.ch1_4.questions.q1_sources;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, exam question Q1.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        System.setProperty("shop.fee", "7");
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println(ctx.getBean(Fee.class).amount());
        ctx.close();
    }
}
