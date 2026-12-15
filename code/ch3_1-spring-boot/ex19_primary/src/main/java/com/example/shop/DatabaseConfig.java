package com.example.shop;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class DatabaseConfig {

    @Bean
    @Primary
    public DataSource shopDatabase() {
        return new DriverManagerDataSource("jdbc:h2:mem:shop");
    }

    @Bean
    public DataSource stockDatabase() {
        return new DriverManagerDataSource("jdbc:h2:mem:stock");
    }
}
