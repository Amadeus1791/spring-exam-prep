package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
class SecondCartTest {

    @Autowired
    Cart cart;

    @Test
    void empty() {
        // Act
        int size = cart.size();
        // Assert
        assertEquals(0, size);
    }
}
