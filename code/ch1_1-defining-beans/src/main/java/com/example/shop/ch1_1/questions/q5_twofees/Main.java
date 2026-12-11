package com.example.shop.ch1_1.questions.q5_twofees;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.ShippingFee;

/**
 * Chapter 1.1, exam question Q5.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class);

        System.out.println(ctx.getBean("free", ShippingFee.class).feeFor(20));
        try {
            System.out.println(ctx.getBean(ShippingFee.class).feeFor(20));
        } catch (RuntimeException e) {
            System.out.println(e.getClass().getSimpleName());
        }

        ctx.close();
    }
}
