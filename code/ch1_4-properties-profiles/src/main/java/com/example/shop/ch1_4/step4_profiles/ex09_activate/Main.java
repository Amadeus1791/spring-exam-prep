package com.example.shop.ch1_4.step4_profiles.ex09_activate;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 4: Profiles.
 * Slide: "Switching profiles on".
 */
public class Main {

    public static void main(String[] args) {
        String pkg = "com.example.shop.ch1_4.step4_profiles.ex09_activate";

        AnnotationConfigApplicationContext late = new AnnotationConfigApplicationContext(pkg);
        late.getEnvironment().setActiveProfiles("test");   // after the start
        System.out.println("set after refresh:        testPayment? " + late.containsBean("testPayment"));
        late.close();

        // the same as starting with -Dspring.profiles.active=test
        System.setProperty("spring.profiles.active", "test");
        AnnotationConfigApplicationContext bySystem = new AnnotationConfigApplicationContext(pkg);
        System.out.println("spring.profiles.active:   testPayment? " + bySystem.containsBean("testPayment"));
        bySystem.close();
    }
}
