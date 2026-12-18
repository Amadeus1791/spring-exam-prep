package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

/** The whole application, to compare the number of beans with the slice. */
@SpringBootTest
class FullContextTest {

    @Autowired
    ApplicationContext context;

    @Test
    void whatIsLoaded() {
        System.out.println("beans in the whole application: " + context.getBeanDefinitionCount());
    }
}
