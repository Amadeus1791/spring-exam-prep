package com.example.shop.ch1_4.step4_profiles.ex13_sameclass;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TwoNamesConfig {

    @Bean("paymentService")
    public PaymentService testPayment() {
        return new PaymentService("test payment");
    }

    @Bean("paymentService")
    public PaymentService cardPayment() {
        return new PaymentService("card payment");
    }
}
