package com.example.shop.ch1_2.step1_handin.ex03_threeways;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.2, Step 1: Hand beans in.
 * Slide: "Ways 3 to 5: constructor, setter, field".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.example.shop.ch1_2.step1_handin.ex03_threeways");
        System.out.println("Constructor:             " + context.getBean(ByConstructor.class).fee());
        System.out.println("Setter with @Autowired:  " + context.getBean(BySetter.class).fee());
        System.out.println("Field with @Autowired:   " + context.getBean(ByField.class).fee());
        System.out.println("Setter, no @Autowired:   " + context.getBean(SetterWithoutAutowired.class).fee());
        System.out.println("Field, no @Autowired:    " + context.getBean(FieldWithoutAutowired.class).fee());
        context.close();
    }
}
