package com.example.shop.ch2_2.step3_callbacks.ex09_rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

/**
 * Chapter 2.2, Step 3: Callbacks.
 * Slide: "RowMapper: one row, one object".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // Java: an interface with one method, written as a class ...
        RowMapper<String> asClass = new RowMapper<String>() {
            @Override
            public String mapRow(ResultSet resultSet, int rowNumber) throws SQLException {
                return resultSet.getString("name");
            }
        };
        // ... and as a lambda: the same object, shorter
        RowMapper<String> asLambda = (resultSet, rowNumber) -> resultSet.getString("name");
        System.out.println("class:  " + jdbcTemplate.query("SELECT name FROM product WHERE id < 3 ORDER BY id", asClass));
        System.out.println("lambda: " + jdbcTemplate.query("SELECT name FROM product WHERE id < 3 ORDER BY id", asLambda));

        // a whole row into a Product
        RowMapper<Product> productMapper = (resultSet, rowNumber) -> new Product(
                resultSet.getInt("id"), resultSet.getString("name"),
                resultSet.getString("brand"), resultSet.getInt("price"));
        Product one = jdbcTemplate.queryForObject("SELECT * FROM product WHERE id = ?", productMapper, 2);
        List<Product> apple = jdbcTemplate.query(
                "SELECT * FROM product WHERE brand = ? ORDER BY id", productMapper, "Apple");
        System.out.println("one:    " + one);
        System.out.println("apple:  " + apple.size() + " products");
        for (Product product : apple) {
            System.out.println("        " + product);
        }
        context.close();
    }
}
