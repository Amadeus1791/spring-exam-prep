package com.example.shop;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.transaction.AfterTransaction;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class MockMvcRollbackTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    JdbcTemplate jdbc;

    @Test
    void add() throws Exception {
        // Act
        ResultActions result = mockMvc.perform(
                post("/products").param("name", "iPad Air"));
        // Assert
        result.andExpect(status().isOk());
    }

    @AfterTransaction
    void afterTransaction() {
        int rows = jdbc.queryForObject(
                "select count(*) from product", Integer.class);
        System.out.println("MockMvc, after the test: " + rows + " rows");
    }
}
