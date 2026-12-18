package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PriceCalculatorTest {

    @Test
    void headphones() {
        // Arrange
        PriceCalculator calculator = new PriceCalculator();
        // Act
        int price = calculator.withDiscount(379, 10);
        // Assert
        assertEquals(341, price);
    }

    @Test
    void macBook() {
        // Arrange
        PriceCalculator calculator = new PriceCalculator();
        // Act
        int price = calculator.withDiscount(1199, 10);
        // Assert
        assertEquals(1080, price);
    }
}
