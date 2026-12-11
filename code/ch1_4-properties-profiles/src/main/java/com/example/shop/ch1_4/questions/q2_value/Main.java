package com.example.shop.ch1_4.questions.q2_value;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, exam question Q2.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println(ctx.getBean(Label.class).text());
        ctx.close();
    }
}
