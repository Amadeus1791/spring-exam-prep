package com.example.shop.ch1_3.step4_postprocessors.ex13_static;

import jakarta.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NonStaticConfig {

    @Autowired
    private PriceService priceService;

    private boolean postConstructRan;

    @Bean
    public BeanFactoryPostProcessor noChanges() {
        return beanFactory -> { };
    }

    @PostConstruct
    public void ready() {
        postConstructRan = true;
    }

    public String describe() {
        return "priceService injected: " + (priceService != null) + ", @PostConstruct ran: " + postConstructRan;
    }
}
