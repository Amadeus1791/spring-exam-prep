package com.example.shop.ch1_2.step3_whichbean.ex06_secondfee;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 3: Which bean?.
 * Slides: "Think first: a second shipping fee", "Answer B: the container does not guess".
 */
public class Main {

    public static void main(String[] args) {

        try {
            new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step3_whichbean.ex06_secondfee");
        } catch (RuntimeException e) {
            Throwable root = e;
            while (root.getCause() != null) {
                root = root.getCause();
            }
            System.out.println("Start fails: " + e.getClass().getSimpleName());
            System.out.println("Cause: " + root.getClass().getSimpleName());
        }

    }
}
