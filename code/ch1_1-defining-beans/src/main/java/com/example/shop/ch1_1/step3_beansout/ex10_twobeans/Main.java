package com.example.shop.ch1_1.step3_beansout.ex10_twobeans;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.shop.ch1_1.domain.ShippingFee;

/**
 * Chapter 1.1, Step 3: Get beans out.
 * Slides: "Think first: two shipping fees", "Answer C: getBean never guesses".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);

        System.out.println("All fees: " + context.getBeansOfType(ShippingFee.class).keySet());
        System.out.println("By name: " + context.getBean("free", ShippingFee.class).feeFor(60));
        try {
            context.getBean(ShippingFee.class);
        } catch (RuntimeException e) {
            System.out.println("By type: " + e.getClass().getSimpleName());
            System.out.println("  " + e.getMessage());
        }

        context.close();
    }
}
