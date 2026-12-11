package com.example.shop.ch1_3.step3_birthdeath.ex09_threeways;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class PriceCache implements InitializingBean, DisposableBean {

    @PostConstruct
    public void postConstruct() {
        System.out.println("  @PostConstruct");
    }

    @Override
    public void afterPropertiesSet() {
        System.out.println("  InitializingBean: afterPropertiesSet()");
    }

    public void open() {
        System.out.println("  initMethod: open()");
    }

    @PreDestroy
    public void preDestroy() {
        System.out.println("  @PreDestroy");
    }

    @Override
    public void destroy() {
        System.out.println("  DisposableBean: destroy()");
    }

    public void shutdown() {
        System.out.println("  destroyMethod: shutdown()");
    }
}
