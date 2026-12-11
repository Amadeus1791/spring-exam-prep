package com.example.shop.ch1_4.step4_profiles.ex07_profiles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.4, Step 4: Profiles.
 * Slide: "Profiles in code".
 */
public class Main {

    private static final String[] NAMES = {"priceService", "testPayment", "cardPayment", "devTools", "fallbackMail"};

    public static void main(String[] args) {
        show("test");
        show("prod");
        show();
    }

    private static void show(String... profiles) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.getEnvironment().setActiveProfiles(profiles);
        context.register(ShopConfig.class);
        context.refresh();
        List<String> found = new ArrayList<>();
        for (String name : NAMES) {
            if (context.containsBean(name)) {
                found.add(name);
            }
        }
        String label = "profiles " + Arrays.toString(profiles) + ":";
        System.out.println(String.format("%-17s", label) + found);
        context.close();
    }
}
