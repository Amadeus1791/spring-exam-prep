package com.example.shop.ch1_3.step3_birthdeath.ex10b_prototypedestroy;

import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 3: Birth and death.
 * Slide: "Cleaning up a prototype yourself".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step3_birthdeath.ex10b_prototypedestroy");
        System.out.println("cart 1: you call close()");
        Cart first = context.getBean(Cart.class);
        first.close();
        System.out.println("cart 2: destroyBean");
        Cart second = context.getBean(Cart.class);
        AutowireCapableBeanFactory factory = context.getAutowireCapableBeanFactory();
        factory.destroyBean(second);
        System.out.println("close");
        context.close();
        System.out.println("closed");
    }
}
