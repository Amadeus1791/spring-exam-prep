package com.example.shop.ch2_1.step4_proxies.ex16_proxy;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan
@EnableAspectJAutoProxy
public class ShopConfig {

    @Bean
    public String shopName() {
        return "TechCorner";
    }
}
