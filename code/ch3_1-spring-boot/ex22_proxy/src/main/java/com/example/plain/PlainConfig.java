package com.example.plain;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.example.shop.CardPaymentService;
import com.example.shop.LogAspect;

// plain Spring, outside the package that Boot scans
@Configuration
@EnableAspectJAutoProxy
public class PlainConfig {

    @Bean
    public CardPaymentService cardPaymentService() {
        return new CardPaymentService();
    }

    @Bean
    public LogAspect logAspect() {
        return new LogAspect();
    }
}
