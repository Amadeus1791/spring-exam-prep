package com.example.shop.ch2_1.questions.q5_twice;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, exam question Q5.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Stock stock = context.getBean(Stock.class);
        System.out.println(stock.take(2));
        context.close();
    }
}
