package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class ShopApplicationTest {

    @Autowired ProductCatalog catalog;
    @Autowired ApplicationContext context;

    @Test
    void whatIsLoaded() {
        System.out.println("controller: " + context.containsBean("productController"));
        System.out.println("context:    " + context.getClass().getSimpleName());
        System.out.println("beans:      " + context.getBeanDefinitionCount());
    }

    @Test
    void fiveProducts() {
        // Act
        List<Product> products = catalog.findAll();
        // Assert
        assertEquals(5, products.size());
    }
}
