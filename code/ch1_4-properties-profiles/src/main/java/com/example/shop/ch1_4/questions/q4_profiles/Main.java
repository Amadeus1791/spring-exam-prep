package com.example.shop.ch1_4.questions.q4_profiles;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, exam question Q4.
 * Answer the question on the slide first, then run this class and compare.
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.getEnvironment().setActiveProfiles("test");
        ctx.scan("com.example.shop.ch1_4.questions.q4_profiles");
        ctx.refresh();
        String[] names = {"catalog", "cardPayment", "simulator", "fallbackMail", "reports"};
        List<String> found = new ArrayList<>();
        for (String name : names) {
            if (ctx.containsBean(name)) {
                found.add(name);
            }
        }
        System.out.println(found);
        ctx.close();
    }
}
