package com.example.shop;

import org.springframework.stereotype.Service;

/** A second service of the shop. The controller does not use it. */
@Service
public class OrderService {

    public String order(long productId) {
        return "ordered product " + productId;
    }
}
