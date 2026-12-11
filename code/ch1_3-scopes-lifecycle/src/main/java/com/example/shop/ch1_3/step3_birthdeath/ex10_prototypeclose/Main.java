package com.example.shop.ch1_3.step3_birthdeath.ex10_prototypeclose;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 3: Birth and death.
 * Slide: "A prototype has no death".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step3_birthdeath.ex10_prototypeclose");
        System.out.println("getBean");
        context.getBean(Cart.class);
        System.out.println("getBean");
        context.getBean(Cart.class);
        System.out.println("close");
        context.close();
        System.out.println("closed");
    }
}
