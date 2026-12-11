package com.example.shop.ch1_3.step4_postprocessors.ex17_plainfactory;

import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.support.RootBeanDefinition;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Chapter 1.3, Step 4: Post processors.
 * Slide: "A BeanFactory without post processors".
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Plain BeanFactory:");
        DefaultListableBeanFactory factory = new DefaultListableBeanFactory();
        factory.registerBeanDefinition("fee", new RootBeanDefinition(FlatFee.class));
        factory.registerBeanDefinition("fieldCheckout", new RootBeanDefinition(FieldCheckout.class));
        factory.registerBeanDefinition("constructorCheckout", new RootBeanDefinition(ConstructorCheckout.class));
        FieldCheckout field = factory.getBean(FieldCheckout.class);
        System.out.println("  FieldCheckout: fee = " + field.fee());
        try {
            factory.getBean(ConstructorCheckout.class);
        } catch (RuntimeException e) {
            System.out.println("  ConstructorCheckout: " + e.getClass().getSimpleName());
        }

        System.out.println("ApplicationContext:");
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.registerBean(FlatFee.class);
        context.registerBean(FieldCheckout.class);
        context.registerBean(ConstructorCheckout.class);
        context.refresh();
        System.out.println("  FieldCheckout: fee set = " + (context.getBean(FieldCheckout.class).fee() != null));
        System.out.println("  ConstructorCheckout: fee set = " + (context.getBean(ConstructorCheckout.class).fee() != null));
        context.close();
    }
}
