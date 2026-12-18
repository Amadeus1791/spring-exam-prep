package com.example.shop;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String first = encoder.encode("pw");
        String second = encoder.encode("pw");
        System.out.println("first:  " + first);
        System.out.println("second: " + second);
        System.out.println("pw:     " + encoder.matches("pw", first) + " " + encoder.matches("pw", second));
        System.out.println("wrong:  " + encoder.matches("wrong", first));
    }
}
