package com.example.shop.ch1_2.step2_constructor.ex05_new;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 2: Which constructor?.
 * Slide: "Without the container: who fills the field?".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step2_constructor.ex05_new");
        System.out.println("Field, from the container:  " + context.getBean(FieldCheckout.class).total(20));

        FieldCheckout byHand = new FieldCheckout();
        try {
            System.out.println("Field, created with new:    " + byHand.total(20));
        } catch (NullPointerException e) {
            System.out.println("Field, created with new:    NullPointerException");
        }

        ConstructorCheckout withFee = new ConstructorCheckout(new FlatShipping());
        System.out.println("Constructor, with new:      " + withFee.total(20));
        context.close();
    }
}
