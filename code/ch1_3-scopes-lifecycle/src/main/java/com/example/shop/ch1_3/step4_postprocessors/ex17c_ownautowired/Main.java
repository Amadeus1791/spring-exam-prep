package com.example.shop.ch1_3.step4_postprocessors.ex17c_ownautowired;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "Your own @Autowired: how AutowiredAnnotationBeanPostProcessor works".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("start");
        var context = new AnnotationConfigApplicationContext("com.example.shop.ch1_3.step4_postprocessors.ex17c_ownautowired");
        Checkout checkout = context.getBean(Checkout.class);
        System.out.println("total for 3: " + checkout.total(3));
        context.close();
    }
}
