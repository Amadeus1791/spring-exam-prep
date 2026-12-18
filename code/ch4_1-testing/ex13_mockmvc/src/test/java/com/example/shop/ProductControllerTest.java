package com.example.shop;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@SpringBootTest
@AutoConfigureMockMvc
class ProductControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void found() throws Exception {
        // Act
        ResultActions result = mockMvc.perform(get("/products/1"));
        // Assert
        result.andExpect(status().isOk())
              .andExpect(jsonPath("$.name").value("MacBook Air 13"));
    }

    @Test
    void missing() throws Exception {
        // Act
        ResultActions result = mockMvc.perform(get("/products/99"));
        // Assert
        result.andExpect(status().isNotFound());
    }

    @Test
    void wrongName() throws Exception {
        // Act
        ResultActions result = mockMvc.perform(get("/products/1"));
        // Assert
        result.andExpect(jsonPath("$.name").value("iPad Air"));
    }
}
