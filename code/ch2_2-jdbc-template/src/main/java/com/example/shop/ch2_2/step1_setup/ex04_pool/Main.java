package com.example.shop.ch2_2.step1_setup.ex04_pool;

import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.zaxxer.hikari.HikariDataSource;

/**
 * Chapter 2.2, Step 1: DataSource and JdbcTemplate.
 * Slides: "Three connections for three calls: is that slow?" and "What the pool changes".
 */
public class Main {

    public static void main(String[] args) throws SQLException {
        System.out.println("--- DriverManagerDataSource, no pool");
        borrowThreeTimes(new DriverManagerDataSource("jdbc:h2:mem:plain"));

        System.out.println("--- HikariDataSource, a pool");
        var pool = new HikariDataSource();
        pool.setJdbcUrl("jdbc:h2:mem:pool");
        pool.setMaximumPoolSize(5);
        borrowThreeTimes(pool);

        System.out.println("--- the pool, two connections at the same time");
        try (Connection first = pool.getConnection();
             Connection second = pool.getConnection()) {
            boolean same = physicalName(first).equals(physicalName(second));
            System.out.println("the same real connection: " + same);
        }
        pool.close();
    }

    static void borrowThreeTimes(DataSource dataSource) throws SQLException {
        for (int i = 0; i < 3; i++) {
            try (Connection connection = dataSource.getConnection()) {
                String name = physicalName(connection);
                System.out.println("borrowed " + connection.getClass().getSimpleName() + " -> " + name);
            }
        }
    }

    // the H2 connection behind it: its toString starts with conn0, conn1, ...
    static String physicalName(Connection connection) throws SQLException {
        Connection physical = connection.unwrap(Connection.class);
        return physical.toString().split(":")[0];
    }
}
