package com.example.shop.ch1_1.step1_start.ex01_containerways;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.shop.ch1_1.domain.CartService;
import com.example.shop.ch1_1.domain.FlatShipping;
import com.example.shop.ch1_1.domain.ProductCatalog;
import com.example.shop.ch1_1.domain.ShippingFee;

@Configuration
public class ShopConfig {

    @Bean
    public ProductCatalog productCatalog() {
        return new ProductCatalog();
    }

    @Bean
    public ShippingFee shippingFee() {
        return new FlatShipping();
    }

    @Bean
    public CartService cartService() {
        return new CartService(productCatalog(), shippingFee());
    }
}
