package com.example.shop.ch1_4.step4_profiles.ex10_samename;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestConfig {

    @Bean
    public PaymentService paymentService() {
        return new PaymentService("test payment");
    }
}
