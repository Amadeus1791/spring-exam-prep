package com.example.shop.ch2_1.step1_aspect.ex02_switches;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@EnableAspectJAutoProxy
public class BothConfig {
    @Bean public Checkout checkout() { return new Checkout(); }
    @Bean public LogAspect logAspect() { return new LogAspect(); }
}
