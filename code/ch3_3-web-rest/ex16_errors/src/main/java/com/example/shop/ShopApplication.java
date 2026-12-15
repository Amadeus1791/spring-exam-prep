package com.example.shop;

import java.util.LinkedHashSet;
import java.util.Set;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        RestTemplate rest = new RestTemplate();
        call(rest, "404:       ", "http://localhost:8080/stock/99");
        call(rest, "500:       ", "http://localhost:8080/stock/broken");
        call(rest, "no server: ", "http://localhost:8099/stock/1");
        System.out.println("--- superclasses");
        for (String line : SUPERCLASSES) {
            System.out.println(line);
        }
        context.close();
    }

    static final Set<String> SUPERCLASSES = new LinkedHashSet<>();

    static void call(RestTemplate rest, String label, String url) {
        try {
            Integer units = rest.getForObject(url, Integer.class);
            System.out.println(label + "units " + units);
        } catch (RestClientException e) {
            System.out.println(label + name(e.getClass()));
            Class<?> type = e.getClass();
            while (type != RestClientException.class) {
                SUPERCLASSES.add(name(type) + " extends " + name(type.getSuperclass()));
                type = type.getSuperclass();
            }
        }
    }

    static String name(Class<?> type) {
        return type.getName().substring(type.getName().lastIndexOf('.') + 1);
    }
}
