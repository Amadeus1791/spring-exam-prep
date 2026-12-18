package com.example.shop;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

class MockitoTest {

    @Test
    void stub() {
        // Arrange
        ProductCatalog catalog = mock(ProductCatalog.class);
        when(catalog.find(1)).thenReturn(
                new Product(1L, "Test laptop", "Acme", 100));
        // Act
        Product one = catalog.find(1);
        Product two = catalog.find(2);
        // Assert
        System.out.println("find(1): " + one.name());
        System.out.println("find(2): " + two);
        System.out.println("findAll: " + catalog.findAll());
        verify(catalog).find(1);
    }
}
