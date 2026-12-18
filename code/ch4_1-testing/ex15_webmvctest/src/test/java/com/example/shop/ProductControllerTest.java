package com.example.shop;

import static org.mockito.Mockito.mockingDetails;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean    // Boot 2.5 (exam): @MockBean
    ProductCatalog catalog;

    @Autowired
    ApplicationContext context;

    @Test
    void found() throws Exception {
        // Arrange
        when(catalog.find(1)).thenReturn(new Product(1L, "Test laptop", "Acme", 100));
        // Act
        ResultActions result = mockMvc.perform(get("/products/1"));
        // Assert
        result.andExpect(status().isOk())
              .andExpect(jsonPath("$.name").value("Test laptop"));
    }

    @Test
    void whatIsLoaded() {
        System.out.println("productController: " + context.containsBean("productController"));
        System.out.println("orderService:      " + context.containsBean("orderService"));
        System.out.println("catalog is a mock: " + mockingDetails(catalog).isMock());
        System.out.println("beans in the slice: " + context.getBeanDefinitionCount());
    }
}
