package com.example.shop.ch2_1.questions.q1_terms;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, question 1: aspect, advice, pointcut and join point in new code.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Stock stock = context.getBean(Stock.class);
        stock.reserve(2);
        stock.reserve(5);
        context.close();
    }
}
