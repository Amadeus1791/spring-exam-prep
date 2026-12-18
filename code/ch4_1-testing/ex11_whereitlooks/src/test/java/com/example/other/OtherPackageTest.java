package com.example.other;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.shop.Product;
import com.example.shop.ProductCatalog;

@SpringBootTest
class OtherPackageTest {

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
