package com.example.shop;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:shop.properties")
public class ShopConfig {

    public ShopConfig() { System.out.println("new context"); }
}
