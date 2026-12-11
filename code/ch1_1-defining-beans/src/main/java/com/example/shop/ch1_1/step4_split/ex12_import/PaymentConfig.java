package com.example.shop.ch1_1.step4_split.ex12_import;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.PaymentGateway;

@Configuration
public class PaymentConfig {

    @Bean
    public PaymentGateway paymentGateway() {
        return new PaymentGateway("CardPay");
    }
}
