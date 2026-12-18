package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class ThirdMockTest {

    @MockitoBean    // Boot 2.5 (exam): @MockBean
    ProductCatalog catalog;

    @Test
    void catalog() {
        // Act
        int size = catalog.findAll().size();
        // Assert
        assertEquals(0, size);
    }
}
