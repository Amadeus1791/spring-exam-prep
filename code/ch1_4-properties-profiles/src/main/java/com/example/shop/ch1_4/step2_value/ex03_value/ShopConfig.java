package com.example.shop.ch1_4.step2_value.ex03_value;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.ComponentScan;

@Configuration
@ComponentScan
@PropertySource("classpath:ch1_4/shop.properties")
public class ShopConfig {
}
