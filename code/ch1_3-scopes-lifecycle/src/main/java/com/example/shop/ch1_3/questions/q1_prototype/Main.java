package com.example.shop.ch1_3.questions.q1_prototype;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, exam question Q1.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext("com.example.shop.ch1_3.questions.q1_prototype");
        Counter a = ctx.getBean(Counter.class);
        a.next();
        a.next();
        Counter b = ctx.getBean(Counter.class);
        System.out.println(a.next() + " " + b.next());
        ctx.close();
    }
}
