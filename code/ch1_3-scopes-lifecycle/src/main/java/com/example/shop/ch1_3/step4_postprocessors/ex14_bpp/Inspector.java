package com.example.shop.ch1_3.step4_postprocessors.ex14_bpp;

import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;

// Sees every bean while it is created.
@Component
public class Inspector implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        System.out.println("  before init: " + beanName);
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        System.out.println("  after init:  " + beanName);
        if (bean instanceof PriceService) {
            return new DiscountPriceService();   // the container keeps what we return
        }
        return bean;
    }
}
