package com.example.shop.ch1_1.questions.q2_names;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.CheckoutDesk;

@Configuration
public class ShopConfig {

    @Bean(name = {"till", "register"})
    public CheckoutDesk desk() {
        return new CheckoutDesk();
    }
}
