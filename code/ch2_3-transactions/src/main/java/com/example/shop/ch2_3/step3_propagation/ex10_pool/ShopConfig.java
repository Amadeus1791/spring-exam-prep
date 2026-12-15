package com.example.shop.ch2_3.step3_propagation.ex10_pool;

import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@ComponentScan
@EnableTransactionManagement
public class ShopConfig {

    // a pool with pool.size connections, filled from the scripts
    @Bean
    public HikariDataSource dataSource(Environment environment) {
        int size = Integer.parseInt(environment.getProperty("pool.size"));
        var pool = new HikariDataSource();
        pool.setJdbcUrl("jdbc:h2:mem:pool" + size);
        pool.setMaximumPoolSize(size);
        pool.setConnectionTimeout(500);   // milliseconds, the default is 30 seconds
        var scripts = new ResourceDatabasePopulator(
                new ClassPathResource("ch2_3/schema.sql"), new ClassPathResource("ch2_3/data.sql"));
        scripts.execute(pool);
        return pool;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public PlatformTransactionManager transactionManager(DataSource dataSource) {
        return new DataSourceTransactionManager(dataSource);
    }
}
