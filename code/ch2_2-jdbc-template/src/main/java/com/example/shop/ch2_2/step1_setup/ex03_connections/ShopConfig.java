package com.example.shop.ch2_2.step1_setup.ex03_connections;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

@Configuration
public class ShopConfig {

    // The database, wrapped in a DataSource that counts getConnection()
    @Bean
    public CountingDataSource dataSource() {
        DataSource database = new EmbeddedDatabaseBuilder()
                .setType(EmbeddedDatabaseType.H2)
                .generateUniqueName(true)
                .addScript("ch2_2/schema.sql")
                .addScript("ch2_2/data.sql")
                .build();
        return new CountingDataSource(database);
    }

    // The template gets the DataSource bean
    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
