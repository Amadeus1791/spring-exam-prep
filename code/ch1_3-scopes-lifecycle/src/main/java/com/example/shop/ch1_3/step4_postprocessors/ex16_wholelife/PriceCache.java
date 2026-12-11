package com.example.shop.ch1_3.step4_postprocessors.ex16_wholelife;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;

public class PriceCache implements BeanNameAware, InitializingBean, DisposableBean {

    public PriceCache() {
        Log.line("constructor");
    }

    @Autowired
    public void setPriceService(PriceService priceService) {
        Log.line("setter injection");
    }

    @Override
    public void setBeanName(String name) {
        Log.line("BeanNameAware: setBeanName(" + name + ")");
    }

    @PostConstruct
    public void postConstruct() {
        Log.line("@PostConstruct");
    }

    @Override
    public void afterPropertiesSet() {
        Log.line("InitializingBean: afterPropertiesSet()");
    }

    public void open() {
        Log.line("initMethod: open()");
    }

    @PreDestroy
    public void preDestroy() {
        Log.line("@PreDestroy");
    }

    @Override
    public void destroy() {
        Log.line("DisposableBean: destroy()");
    }

    public void shutdown() {
        Log.line("destroyMethod: shutdown()");
    }
}
