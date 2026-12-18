package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
@TestPropertySource(properties = "shop.delivery-fee=0.00")
class TestFeeTest {

    @Value("${shop.delivery-fee}")
    String fee;

    @Test
    void fee() {
        // Act
        System.out.println("fee: " + fee);
        // Assert
        assertEquals("0.00", fee);
    }
}
