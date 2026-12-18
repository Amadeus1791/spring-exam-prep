package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
class WhatIsStartedTest {

    @Autowired
    ApplicationContext context;

    @Test
    void whatIsStarted() {
        System.out.println("context: " + context.getClass().getSimpleName());
        System.out.println("beans:   " + context.getBeanDefinitionCount());
    }
}
