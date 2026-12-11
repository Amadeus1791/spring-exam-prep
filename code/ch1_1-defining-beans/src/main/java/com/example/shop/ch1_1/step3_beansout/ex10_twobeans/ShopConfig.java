package com.example.shop.ch1_1.step3_beansout.ex10_twobeans;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.FlatShipping;
import com.example.shop.ch1_1.domain.FreeShippingOver;
import com.example.shop.ch1_1.domain.ShippingFee;

@Configuration
public class ShopConfig {

    @Bean
    public ShippingFee flatShipping() {
        return new FlatShipping();
    }

    @Bean(name = "free")
    public ShippingFee freeShippingOver50() {
        return new FreeShippingOver(50);
    }
}
