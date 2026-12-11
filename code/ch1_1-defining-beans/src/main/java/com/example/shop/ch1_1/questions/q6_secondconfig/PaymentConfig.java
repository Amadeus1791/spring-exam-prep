package com.example.shop.ch1_1.questions.q6_secondconfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.PaymentGateway;

@Configuration
public class PaymentConfig {

    @Bean
    public PaymentGateway gateway() {
        return new PaymentGateway("CardPay");
    }
}
