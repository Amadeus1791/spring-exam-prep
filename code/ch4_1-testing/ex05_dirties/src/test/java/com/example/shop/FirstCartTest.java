package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
@DirtiesContext
class FirstCartTest {

    @Autowired
    Cart cart;

    @Test
    void add() {
        // Act
        cart.add("iPad Air");
        // Assert
        assertEquals(1, cart.size());
    }
}
