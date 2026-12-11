package com.example.shop.ch1_1.step2_beansin.ex05_names;

import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.1, Step 2: Put beans in.
 * Slide: "Way 1: the bean name".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);

        System.out.println("till == register: " + (context.getBean("till") == context.getBean("register")));
        System.out.println("Aliases of checkout: " + Arrays.toString(context.getAliases("checkout")));
        System.out.println("Is there a bean 'desk'? " + context.containsBean("desk"));

        context.close();
    }
}
