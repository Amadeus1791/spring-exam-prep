package com.example.shop.ch1_1.step2_beansin.ex08_scanoptions;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.1, Step 2: Put beans in.
 * Slides: "Way 2: a name of your own", "Where the scan looks", "Filters: leave out, take in".
 */
public class Main {

    public static void main(String[] args) {
        show(OnePackage.class);
        show(ByClass.class);
        show(TwoPackages.class);
        show(WithoutRepositories.class);
        show(TakeInPriceList.class);

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(OnePackage.class);
        System.out.println("prices? " + context.containsBean("prices"));
        System.out.println("priceService? " + context.containsBean("priceService"));
        context.close();
    }

    // Prints the beans the scan found: without Spring's own beans and without the configuration class.
    private static void show(Class<?> config) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(config);
        List<String> found = new ArrayList<>();
        for (String name : context.getBeanDefinitionNames()) {
            boolean springOwn = name.startsWith("org.springframework");
            boolean configBean = config.isAssignableFrom(context.getType(name));
            if (!springOwn && !configBean) {
                found.add(name);
            }
        }
        System.out.println(config.getSimpleName() + ": " + found);
        context.close();
    }
}
