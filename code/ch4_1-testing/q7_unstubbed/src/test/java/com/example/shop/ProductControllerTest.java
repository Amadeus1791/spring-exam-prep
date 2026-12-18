package com.example.shop;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MvcResult;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean    // Boot 2.5 (exam): @MockBean
    ProductCatalog catalog;

    @Test
    void one() throws Exception {
        MvcResult result = mockMvc.perform(
                get("/products/1")).andReturn();
        MockHttpServletResponse response =
                result.getResponse();
        System.out.println(response.getStatus()
                + " [" + response.getContentAsString() + "]");
    }
}
