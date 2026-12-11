package com.example.shop.ch1_2.step1_handin.ex02_beanparam;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_2.domain.ShippingFee;

@Configuration
public class ShopConfig {

    @Bean
    public ShippingFee shippingFee() {
        return total -> 5;
    }

    // Spring sees the parameter and hands in the ShippingFee bean.
    @Bean
    public CheckoutService checkoutService(ShippingFee shippingFee) {
        return new CheckoutService(shippingFee);
    }
}
