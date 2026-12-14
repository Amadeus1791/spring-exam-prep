package com.example.shop.ch2_1.step1_aspect.ex02_switches;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NoEnableConfig {
    @Bean public Checkout checkout() { return new Checkout(); }
    @Bean public LogAspect logAspect() { return new LogAspect(); }
}
