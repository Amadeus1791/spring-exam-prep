package com.example.starter;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// a starter of another team: outside the package that Boot scans
@Configuration
public class ShopAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public PriceFormatter priceFormatter() {
        return new PriceFormatter("EUR");
    }
}
