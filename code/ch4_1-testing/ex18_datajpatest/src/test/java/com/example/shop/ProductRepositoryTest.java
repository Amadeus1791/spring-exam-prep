package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Connection;

import javax.sql.DataSource;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.ApplicationContext;

@DataJpaTest
@TestMethodOrder(OrderAnnotation.class)
class ProductRepositoryTest {

    @Autowired
    TestEntityManager entityManager;

    @Autowired
    ProductRepository repository;

    @Test @Order(1)
    void save() {
        // Arrange
        entityManager.persist(
                new Product("Test laptop", 100));
        // Act
        long count = repository.count();
        // Assert
        assertEquals(1, count);
    }

    @Test @Order(2)
    void rolledBack() {
        // Act
        long count = repository.count();
        // Assert
        assertEquals(0, count);
    }

    @Autowired
    ApplicationContext context;

    @Autowired
    DataSource dataSource;

    @Test @Order(3)
    void whatIsLoaded() throws Exception {
        try (Connection connection = dataSource.getConnection()) {
            String url = connection.getMetaData().getURL();
            System.out.println("database:     " + url.substring(0, url.lastIndexOf(':') + 1) + "...");
        }
        System.out.println("orderService: " + context.containsBean("orderService"));
    }
}
