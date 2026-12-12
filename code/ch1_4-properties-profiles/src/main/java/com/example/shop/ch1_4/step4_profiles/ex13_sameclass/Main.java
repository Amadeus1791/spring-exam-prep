package com.example.shop.ch1_4.step4_profiles.ex13_sameclass;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.example.shop.ch1_4.step4_profiles.ex13_sameclass.scan.ScanConfig;

/**
 * Chapter 1.4, Step 4: Profiles.
 * Slides: "Think first: one bean name twice in one class", its answer,
 * "Overloaded @Bean methods", "A @Component and a @Bean with one name".
 * "on" / "off": setAllowBeanDefinitionOverriding(true / false), off as in Spring Boot.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("--- two methods, one class");
        run(TwoNamesConfig.class, true);
        run(TwoNamesConfig.class, false);
        System.out.println("--- overloaded");
        run(OverloadConfig.class, true);
        run(OverloadConfig.class, false);
        System.out.println("--- @Component and @Bean");
        run(ScanConfig.class, true);
        run(ScanConfig.class, false);
    }

    private static void run(Class<?> config, boolean overriding) {
        String label = overriding ? "on:  " : "off: ";
        var context = new AnnotationConfigApplicationContext();
        context.setAllowBeanDefinitionOverriding(overriding);
        context.register(config);
        try {
            context.refresh();
            Object bean = context.getBean("paymentService");
            String kind;
            if (bean instanceof PaymentService) {
                kind = ((PaymentService) bean).kind();
            } else {
                kind = ((com.example.shop.ch1_4.step4_profiles.ex13_sameclass.scan.PaymentService) bean).kind();
            }
            System.out.println(label + kind);
            context.close();
        } catch (RuntimeException e) {
            System.out.println(label + e.getClass().getSimpleName());
        }
    }
}
