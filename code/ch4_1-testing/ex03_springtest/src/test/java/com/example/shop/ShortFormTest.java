package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
class ShortFormTest {

    @Autowired
    ProductCatalog catalog;

    @Test
    void fiveProducts() {
        // Act
        List<Product> products = catalog.findAll();
        // Assert
        assertEquals(5, products.size());
    }
}
