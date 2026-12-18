package com.example.shop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);

        // the encoder Spring uses when there is no PasswordEncoder bean
        PasswordEncoder encoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();
        String encoded = encoder.encode("pw");
        System.out.println("encode: " + encoded.substring(0, 15) + "...");
        try {
            encoder.matches("pw", "pw");
        } catch (IllegalArgumentException e) {
            System.out.println("no id:  " + e.getMessage());
        }
    }
}
