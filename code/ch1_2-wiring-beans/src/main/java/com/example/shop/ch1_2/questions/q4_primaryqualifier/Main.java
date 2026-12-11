package com.example.shop.ch1_2.questions.q4_primaryqualifier;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_2.domain.ShippingFee;

/**
 * Chapter 1.2, exam question Q4.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.shop.ch1_2.questions.q4_primaryqualifier");
        System.out.println(context.getBean(CheckoutService.class).total(40));
        System.out.println(context.getBean(ShippingFee.class).feeFor(40));
        context.close();
    }
}
