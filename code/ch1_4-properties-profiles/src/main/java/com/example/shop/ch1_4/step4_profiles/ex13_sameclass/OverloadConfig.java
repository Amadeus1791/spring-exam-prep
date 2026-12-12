package com.example.shop.ch1_4.step4_profiles.ex13_sameclass;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class OverloadConfig {

    @Bean
    public PaymentService paymentService() {
        return new PaymentService("test payment");
    }

    @Bean
    public PaymentService paymentService(
            Environment env) {
        return new PaymentService("card payment");
    }
}
