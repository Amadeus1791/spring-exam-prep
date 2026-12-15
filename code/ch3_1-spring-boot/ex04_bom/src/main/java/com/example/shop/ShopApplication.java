package com.example.shop;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootVersion;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.SpringVersion;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) throws SQLException {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        DataSource dataSource = context.getBean(DataSource.class);
        System.out.println("Spring Boot: " + SpringBootVersion.getVersion());
        System.out.println("Spring:      " + SpringVersion.getVersion());
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("H2:          " + connection.getMetaData().getDriverVersion());
        }
        context.close();
    }
}
