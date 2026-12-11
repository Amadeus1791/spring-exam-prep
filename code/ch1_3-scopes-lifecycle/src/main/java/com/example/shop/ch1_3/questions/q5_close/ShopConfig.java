package com.example.shop.ch1_3.questions.q5_close;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class ShopConfig {

    @Bean
    @Scope("prototype")
    public Basket basket() {
        return new Basket();
    }

    @Bean
    public Connection connection() {
        return new Connection();
    }
}
