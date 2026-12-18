package com.example.shop;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class ShopConfig {

    public ShopConfig() { System.out.println("new context"); }

    @Bean @Profile("test")
    public Payment testPayment() { return new Payment("test payment"); }

    @Bean @Profile("!test")
    public Payment cardPayment() { return new Payment("card payment"); }
}
