package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.AnnotatedElementUtils;

@SpringBootApplication
public class ShopApplication {

    @Bean
    public String shopName() {
        return "TechCorner";
    }

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        boolean configuration = AnnotatedElementUtils.hasAnnotation(ShopApplication.class, Configuration.class);
        System.out.println("@Configuration: " + configuration);
        System.out.println("shopName: " + context.getBean("shopName"));
        System.out.println("class: " + context.getBean(ShopApplication.class).getClass().getSimpleName());
        context.close();
    }
}
