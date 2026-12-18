package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SecondTest {

    @Autowired
    ProductCatalog catalog;

    @Test
    void catalog() {
        // Act
        int size = catalog.findAll().size();
        // Assert
        assertEquals(5, size);
    }
}
