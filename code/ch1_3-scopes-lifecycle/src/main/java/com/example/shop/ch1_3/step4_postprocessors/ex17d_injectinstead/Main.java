package com.example.shop.ch1_3.step4_postprocessors.ex17d_injectinstead;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "When do you use an Aware interface?".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(InjectConfig.class);
        context.getBean(StatusPage.class).print();
        context.close();
    }
}
