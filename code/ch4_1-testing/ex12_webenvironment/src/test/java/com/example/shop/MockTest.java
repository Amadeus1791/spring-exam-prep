package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class MockTest {

    @Autowired
    ApplicationContext context;

    @Test
    void whatIsStarted() {
        System.out.println("MOCK: " + context.getClass().getSimpleName());
    }
}
