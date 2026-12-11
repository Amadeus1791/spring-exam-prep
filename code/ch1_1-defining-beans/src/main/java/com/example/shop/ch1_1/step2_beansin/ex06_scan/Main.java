package com.example.shop.ch1_1.step2_beansin.ex06_scan;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.1, Step 2: Put beans in.
 * Slides: "Way 2: @Component and the scan", "Way 2: what the scan found".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ScanConfig.class);

        for (String name : context.getBeanDefinitionNames()) {
            if (!name.startsWith("org.springframework")) {
                System.out.println(name);
            }
        }
        System.out.println("newsletter? " + context.containsBean("newsletter"));

        context.close();
    }
}
