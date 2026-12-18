package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "shop.name=Test shop")
class PropertiesTest {

    @Autowired
    ShopInfo info;

    @Test
    void name() {
        // Act
        String name = info.name();
        System.out.println("name: " + name);
        // Assert
        assertEquals("Test shop", name);
    }
}
