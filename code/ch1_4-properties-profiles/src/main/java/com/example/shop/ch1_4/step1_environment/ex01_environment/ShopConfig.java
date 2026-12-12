package com.example.shop.ch1_4.step1_environment.ex01_environment;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:ch1_4/shop.properties")
public class ShopConfig {
}
