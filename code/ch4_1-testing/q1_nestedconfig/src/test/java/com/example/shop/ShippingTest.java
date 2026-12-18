package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig
class ShippingTest {

    @Configuration
    static class Config {
        @Bean
        Shipping shipping() {
            return new Shipping(5);
        }
    }

    @Autowired
    Shipping shipping;

    @Test
    void fee() {
        assertEquals(5, shipping.fee());
    }
}
