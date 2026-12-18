package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
@ActiveProfiles("test")
class TestProfileTest {

    @Autowired
    Payment payment;

    @Test
    void payment() {
        // Act
        String name = payment.name();
        // Assert
        assertEquals("test payment", name);
    }
}
