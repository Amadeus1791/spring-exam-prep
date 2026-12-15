package com.example.shop;

import javax.sql.DataSource;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        DataSource dataSource = context.getBean(DataSource.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);
        PlatformTransactionManager manager = context.getBean(PlatformTransactionManager.class);
        Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM product", Integer.class);
        System.out.println("DataSource:         " + dataSource.getClass().getSimpleName());
        System.out.println("JdbcTemplate:       found");
        System.out.println("TransactionManager: " + manager.getClass().getSimpleName());
        System.out.println("products:           " + count);
        context.close();
    }
}
