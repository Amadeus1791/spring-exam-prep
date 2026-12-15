package com.example.shop.ch2_2.step3_callbacks.ex11_extractor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;

/**
 * Chapter 2.2, Step 3: Callbacks.
 * Slide: "ResultSetExtractor: all rows, one result".
 */
public class Main {

    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(ShopConfig.class);
        JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

        // called once with the whole ResultSet: it moves through the rows itself
        ResultSetExtractor<Map<String, List<String>>> namesPerBrand = resultSet -> {
            Map<String, List<String>> names = new TreeMap<>();
            while (resultSet.next()) {
                String brand = resultSet.getString("brand");
                names.putIfAbsent(brand, new ArrayList<>());
                List<String> list = names.get(brand);
                list.add(resultSet.getString("name"));
            }
            return names;
        };
        Map<String, List<String>> names = jdbcTemplate.query("SELECT brand, name FROM product ORDER BY id", namesPerBrand);
        System.out.println(names);
        context.close();
    }
}
