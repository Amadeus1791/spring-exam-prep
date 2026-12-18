package com.example.shop;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest
@AutoConfigureMockMvc
class MockMvcErrorTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void stock() throws Exception {
        // Act
        ResultActions result = mockMvc.perform(get("/stock"));
        // Assert
        result.andExpect(status().isInternalServerError());
    }
}
