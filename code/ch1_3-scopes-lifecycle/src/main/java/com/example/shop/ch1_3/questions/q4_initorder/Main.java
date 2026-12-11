package com.example.shop.ch1_3.questions.q4_initorder;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, exam question Q4.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(StockConfig.class);
        System.out.println();
        ctx.close();
    }
}
