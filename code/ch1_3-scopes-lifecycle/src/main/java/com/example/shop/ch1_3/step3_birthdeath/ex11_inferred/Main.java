package com.example.shop.ch1_3.step3_birthdeath.ex11_inferred;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 3: Birth and death.
 * Slides: "Think first: a close() nobody annotated", "Answer C: @Bean looks for a close() method".
 */
public class Main {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(CloseConfig.class);
        System.out.println("close");
        context.close();
    }
}
