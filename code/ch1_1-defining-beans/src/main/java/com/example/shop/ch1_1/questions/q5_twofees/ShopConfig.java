package com.example.shop.ch1_1.questions.q5_twofees;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.FlatShipping;
import com.example.shop.ch1_1.domain.FreeShippingOver;
import com.example.shop.ch1_1.domain.ShippingFee;

@Configuration
public class ShopConfig {

    @Bean
    public ShippingFee flat() {
        return new FlatShipping();
    }

    @Bean
    public ShippingFee free() {
        return new FreeShippingOver(50);
    }
}
