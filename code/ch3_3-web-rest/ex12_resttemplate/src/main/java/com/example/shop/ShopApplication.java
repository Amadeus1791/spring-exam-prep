package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        RestTemplate rest = new RestTemplate();
        Integer units = rest.getForObject("http://localhost:8080/stock/{id}", Integer.class, 1);
        System.out.println("units:   " + units);
        Product product = rest.getForObject("http://localhost:8080/products/{id}", Product.class, 2);
        System.out.println("product: " + product);
        context.close();
    }
}
