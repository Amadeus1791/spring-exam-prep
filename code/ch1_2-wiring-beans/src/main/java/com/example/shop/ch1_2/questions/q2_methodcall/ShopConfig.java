package com.example.shop.ch1_2.questions.q2_methodcall;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
public class ShopConfig {

    @Bean
    public Catalog catalog() {
        return new Catalog();
    }

    @Bean
    public List<Catalog> catalogs() {
        return List.of(catalog(), catalog());
    }
}
