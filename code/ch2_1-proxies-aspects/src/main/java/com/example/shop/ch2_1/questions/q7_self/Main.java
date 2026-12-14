package com.example.shop.ch2_1.questions.q7_self;

import java.util.List;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, exam question Q7.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        Cart cart = context.getBean(Cart.class);
        cart.addAll(List.of("ThinkPad", "MacBook"));
        cart.add("LG TV");
        context.close();
    }
}
