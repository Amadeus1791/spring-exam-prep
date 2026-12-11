package com.example.shop.ch1_3.step1_scopes.ex01_singleton;

import java.util.Arrays;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 1: Scopes.
 * Slide: "Singleton: one per container, not one per class".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext one = new AnnotationConfigApplicationContext(OneCartConfig.class);
        AnnotationConfigApplicationContext two = new AnnotationConfigApplicationContext(OneCartConfig.class);
        Cart fromOne = one.getBean(Cart.class);
        Cart fromTwo = two.getBean(Cart.class);
        System.out.println("Two containers, same cart:   " + (fromOne == fromTwo));

        AnnotationConfigApplicationContext three = new AnnotationConfigApplicationContext(TwoCartsConfig.class);
        String[] names = three.getBeanNamesForType(Cart.class);
        System.out.println("Cart beans in one container: " + Arrays.toString(names));
        System.out.println("Same object:                 " + (three.getBean("annasCart") == three.getBean("bensCart")));
        one.close();
        two.close();
        three.close();
    }
}
