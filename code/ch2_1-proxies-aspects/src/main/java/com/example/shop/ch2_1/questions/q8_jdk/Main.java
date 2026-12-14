package com.example.shop.ch2_1.questions.q8_jdk;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 2.1, exam question Q8.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ShopConfig.class);
        try {
            MailNotifier notifier = context.getBean(MailNotifier.class);
            notifier.send("paid");
        } catch (Exception e) {
            System.out.println(e.getClass().getSimpleName());
        }
        context.close();
    }
}
