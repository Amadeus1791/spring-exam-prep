package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.ApplicationContext;

@SpringBootTest(webEnvironment =
        WebEnvironment.RANDOM_PORT)
class RandomPortTest {

    @Autowired
    ApplicationContext context;

    @LocalServerPort
    int port;

    @Test
    void whatIsStarted() {
        System.out.println("RANDOM_PORT: " + context.getClass().getSimpleName());
        System.out.println("port set: " + (port > 0));
    }
}
