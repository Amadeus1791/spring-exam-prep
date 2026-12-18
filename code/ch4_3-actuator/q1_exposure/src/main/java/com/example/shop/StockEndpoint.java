package com.example.shop;

import java.util.Map;
import java.util.TreeMap;

import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.boot.actuate.endpoint.annotation.Selector;
import org.springframework.boot.actuate.endpoint.annotation.WriteOperation;
import org.springframework.stereotype.Component;

@Component
@Endpoint(id = "stock")
public class StockEndpoint {

    private final Map<String, Integer> items = new TreeMap<>();

    public StockEndpoint() {
        items.put("tv", 3);
        items.put("laptop", 5);
    }

    @ReadOperation   // GET /actuator/stock
    public Map<String, Integer> all() {
        return items;
    }

    @ReadOperation   // GET /actuator/stock/{product}
    public Integer one(@Selector String product) {
        return items.get(product);
    }

    @WriteOperation  // POST /actuator/stock/{product}
    public void set(@Selector String product, int count) {
        items.put(product, count);
    }
}
