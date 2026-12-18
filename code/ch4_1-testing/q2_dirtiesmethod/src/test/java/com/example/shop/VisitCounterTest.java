package com.example.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;

@SpringJUnitConfig(ShopConfig.class)
@TestMethodOrder(OrderAnnotation.class)
class VisitCounterTest {

    @Autowired
    VisitCounter counter;

    @Test
    @Order(1)
    @DirtiesContext
    void a() {
        assertEquals(1, counter.add());
    }

    @Test
    @Order(2)
    void b() {
        assertEquals(1, counter.add());
    }

    @Test
    @Order(3)
    void c() {
        assertEquals(1, counter.add());
    }
}
