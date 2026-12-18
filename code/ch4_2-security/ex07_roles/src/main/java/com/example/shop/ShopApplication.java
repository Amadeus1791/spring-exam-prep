package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.security.core.userdetails.UserDetailsService;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        UserDetailsService users = context.getBean(UserDetailsService.class);
        System.out.println("ben: " + users.loadUserByUsername("ben").getAuthorities());
        System.out.println("cid: " + users.loadUserByUsername("cid").getAuthorities());
    }
}
