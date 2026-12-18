package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
class NoProfileTest {

    @Autowired
    Payment payment;

    @Test
    void payment() {
        // Act
        String name = payment.name();
        // Assert
        assertEquals("card payment", name);
    }
}
