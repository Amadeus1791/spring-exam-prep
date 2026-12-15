package com.example.shop.ch2_2.step1_setup.ex01_plainjdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.jdbc.datasource.embedded.EmbeddedDatabase;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

/**
 * Chapter 2.2, Step 1: DataSource and JdbcTemplate.
 * Slide: "One product with plain JDBC".
 */
public class Main {

    public static void main(String[] args) {
        // No container here: only the database, built by a Spring helper class
        EmbeddedDatabase dataSource = new EmbeddedDatabaseBuilder()
                .setType(EmbeddedDatabaseType.H2)
                .addScript("ch2_2/schema.sql")
                .addScript("ch2_2/data.sql")
                .build();
        System.out.println(findById(dataSource, 1));
        dataSource.shutdown();
    }

    static Product findById(DataSource dataSource, int id) {
        String sql = "SELECT id, name, brand, price FROM product WHERE id = ?";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) { return null; }
                return new Product(resultSet.getInt("id"), resultSet.getString("name"),
                        resultSet.getString("brand"), resultSet.getInt("price"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Could not read product " + id, e);
        }
    }
}
