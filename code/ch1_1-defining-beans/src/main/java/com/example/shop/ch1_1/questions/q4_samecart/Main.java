package com.example.shop.ch1_1.questions.q4_samecart;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.1, exam question Q4.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(ShopConfig.class);

        Cart a = ctx.getBean(Cart.class);
        Cart b = ctx.getBean("cart", Cart.class);
        System.out.println(a == b);
        System.out.println(ctx.containsBean("cart"));

        ctx.close();
    }
}
