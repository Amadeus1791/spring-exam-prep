package com.example.shop.app;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.shop.data.ProductRepository;
import com.example.shop.data.SampleData;

@SpringBootApplication
@EnableJpaRepositories("com.example.shop.data")
@EntityScan("com.example.shop.data")
public class ShopApplication {

    public static void main(String[] args) {
        try {
            ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
            try {
                ProductRepository products = context.getBean(ProductRepository.class);
                products.saveAll(SampleData.products());
                System.out.println("products: " + products.count());
            } catch (NoSuchBeanDefinitionException e) {
                System.out.println(e.getClass().getSimpleName());
            }
            context.close();
        } catch (Exception e) {
            Throwable cause = e;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            System.out.println("start fails: " + e.getClass().getSimpleName());
            System.out.println("cause:       " + cause.getClass().getSimpleName());
            System.out.println(cause.getMessage());
        }
    }
}
