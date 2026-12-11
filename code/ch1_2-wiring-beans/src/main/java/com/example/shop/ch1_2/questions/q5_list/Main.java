package com.example.shop.ch1_2.questions.q5_list;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_2.domain.ShippingFee;

/**
 * Chapter 1.2, exam question Q5.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.shop.ch1_2.questions.q5_list");
        System.out.println(context.getBean(FeeTable.class).count());
        System.out.println(context.getBean(ShippingFee.class).feeFor(10));
        context.close();
    }
}
