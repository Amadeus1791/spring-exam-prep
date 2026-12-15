package com.example.shop;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ShopApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ShopApplication.class, args);
        ProductRepository products = context.getBean(ProductRepository.class);
        products.saveAll(SampleData.products());
        System.out.println("entityManagerFactory: " + context.containsBean("entityManagerFactory"));
        System.out.println("transactionManager:   " + context.getBean(PlatformTransactionManager.class).getClass().getSimpleName());
        System.out.println("dataSource:           " + context.getBean(DataSource.class).getClass().getSimpleName());
        System.out.println("jdbcTemplate:         " + context.getBeanNamesForType(JdbcTemplate.class).length);
        context.close();
    }
}
