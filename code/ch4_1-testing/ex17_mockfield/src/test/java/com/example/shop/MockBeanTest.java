package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class MockBeanTest {

    @MockitoBean    // Boot 2.5 (exam): @MockBean
    ProductCatalog catalog;

    @Autowired
    ProductController controller;

    @Test
    void name() {
        // Arrange
        when(catalog.find(1)).thenReturn(
                new Product(1L, "Test laptop", "Acme", 100));
        // Act
        Product product = controller.one(1).getBody();
        // Assert
        assertEquals("Test laptop", product.name());
    }
}
