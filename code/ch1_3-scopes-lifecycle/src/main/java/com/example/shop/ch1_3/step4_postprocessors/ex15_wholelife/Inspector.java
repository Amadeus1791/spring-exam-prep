package com.example.shop.ch1_3.step4_postprocessors.ex15_wholelife;

import org.springframework.beans.factory.config.BeanPostProcessor;

public class Inspector implements BeanPostProcessor {

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) {
        if (bean instanceof PriceCache) {
            Log.line("BeanPostProcessor: before init");
        }
        return bean;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) {
        if (bean instanceof PriceCache) {
            Log.line("BeanPostProcessor: after init");
        }
        return bean;
    }
}
