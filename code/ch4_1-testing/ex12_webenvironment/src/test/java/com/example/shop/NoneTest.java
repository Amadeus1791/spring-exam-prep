package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.context.ApplicationContext;

@SpringBootTest(webEnvironment = WebEnvironment.NONE)
class NoneTest {

    @Autowired
    ApplicationContext context;

    @Test
    void whatIsStarted() {
        System.out.println("NONE: " + context.getClass().getSimpleName());
    }
}
