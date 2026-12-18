package com.example.shop;

import static org.mockito.Mockito.mockingDetails;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProductController.class)
class BeansTest {

    @MockitoBean    // Boot 2.5 (exam): @MockBean
    ProductCatalog catalog;

    @Autowired
    ApplicationContext context;

    @Test
    void beans() {
        System.out.println("shopErrors:   " + context.containsBean("shopErrors"));
        System.out.println("orderService: " + context.containsBean("orderService"));
        System.out.println("shopClock:    " + context.containsBean("shopClock"));
        System.out.println("MockMvc:      " + context.getBeanNamesForType(MockMvc.class).length);
        System.out.println("catalog mock: " + mockingDetails(context.getBean(ProductCatalog.class)).isMock());
    }
}
