package com.example.shop;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class StockClient {

    private final RestTemplate rest;

    public StockClient(RestTemplate rest) {
        this.rest = rest;
    }

    public Integer units(long id) {
        return rest.getForObject("http://localhost:8080/stock/{id}", Integer.class, id);
    }
}
