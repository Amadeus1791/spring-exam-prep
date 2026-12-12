package com.example.shop.ch1_4.step4_profiles.ex13_sameclass.scan;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class ScanConfig {

    @Bean
    public PaymentService paymentService() {
        return new TestPayment();
    }
}
