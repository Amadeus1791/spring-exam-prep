package com.example.shop.ch1_3.step4_postprocessors.ex15_aware;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

// Asks the container for two pieces of information: its own name and the container.
public class ShopInfo implements BeanNameAware, ApplicationContextAware {

    private String name;
    private ApplicationContext context;

    public ShopInfo() {
        System.out.println("1. constructor");
    }

    @Override
    public void setBeanName(String name) {
        this.name = name;
        System.out.println("2. BeanNameAware: setBeanName(" + name + ")");
    }

    @Override
    public void setApplicationContext(ApplicationContext context) {
        this.context = context;
        System.out.println("3. ApplicationContextAware: setApplicationContext(...)");
    }

    @PostConstruct
    public void postConstruct() {
        System.out.println("4. @PostConstruct: I am " + name
                + ", priceService in my container: " + context.containsBean("priceService"));
    }
}
