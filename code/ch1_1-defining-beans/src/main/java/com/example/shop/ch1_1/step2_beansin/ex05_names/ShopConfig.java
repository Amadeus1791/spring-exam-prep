package com.example.shop.ch1_1.step2_beansin.ex05_names;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.CheckoutDesk;

@Configuration
public class ShopConfig {

    // One bean, three names.
    @Bean(name = {"checkout", "till", "register"})
    public CheckoutDesk desk() {
        return new CheckoutDesk();
    }
}
