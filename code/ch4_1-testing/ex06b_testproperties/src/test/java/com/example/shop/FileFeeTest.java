package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
class FileFeeTest {

    @Value("${shop.delivery-fee}")
    String fee;

    @Test
    void fee() {
        // Act
        System.out.println("fee: " + fee);
        // Assert
        assertEquals("4.90", fee);
    }
}
