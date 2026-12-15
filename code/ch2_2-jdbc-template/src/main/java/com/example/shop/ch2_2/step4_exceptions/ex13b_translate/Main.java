package com.example.shop.ch2_2.step4_exceptions.ex13b_translate;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * Chapter 2.2, Step 4: Exceptions.
 * Slides: "Plain JDBC: an SQLException and two codes", "The same mistake through the template".
 * The table is called product, the SQL says products.
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        DataSource dataSource = context.getBean(DataSource.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // plain JDBC
        try (Connection connection = dataSource.getConnection()) {
            Statement statement = connection.createStatement();
            statement.executeQuery("SELECT COUNT(*) FROM products");
        } catch (SQLException e) {
            System.out.println("plain JDBC:  " + e.getClass().getSimpleName());
            System.out.println("error code:  " + e.getErrorCode());
            System.out.println("SQL state:   " + e.getSQLState());
        }

        // the same mistake through the template
        try {
            jdbcTemplate.queryForObject("SELECT COUNT(*) FROM products", Integer.class);
        } catch (DataAccessException e) {
            System.out.println("template:    " + e.getClass().getSimpleName());
            System.out.println("cause:       " + e.getCause().getClass().getSimpleName());
        }
        context.close();
    }
}
