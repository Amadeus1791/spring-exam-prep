package com.example.shop;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) throws SQLException {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        DataSource dataSource = context.getBean(DataSource.class);
        System.out.println("DataSource beans:   " + context.getBeanNamesForType(DataSource.class).length);
        System.out.println("class:              " + dataSource.getClass().getSimpleName());
        try (Connection connection = dataSource.getConnection()) {
            System.out.println("URL:                " + connection.getMetaData().getURL());
        }
        System.out.println("JdbcTemplate beans: " + context.getBeanNamesForType(JdbcTemplate.class).length);
        context.close();
    }
}
