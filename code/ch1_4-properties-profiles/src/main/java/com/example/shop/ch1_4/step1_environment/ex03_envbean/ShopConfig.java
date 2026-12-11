package com.example.shop.ch1_4.step1_environment.ex03_envbean;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan
@PropertySource("classpath:ch1_4/shop.properties")
public class ShopConfig {
}
