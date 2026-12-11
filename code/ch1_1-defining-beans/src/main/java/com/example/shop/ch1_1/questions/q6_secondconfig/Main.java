package com.example.shop.ch1_1.questions.q6_secondconfig;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.PaymentGateway;

/**
 * Chapter 1.1, exam question Q6.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class);
        System.out.println("started");
        try {
            System.out.println(ctx.getBean(PaymentGateway.class).provider());
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getSimpleName());
        }
        ctx.close();
    }
}
