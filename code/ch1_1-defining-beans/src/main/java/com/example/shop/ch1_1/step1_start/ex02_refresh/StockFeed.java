package com.example.shop.ch1_1.step1_start.ex02_refresh;

// Connects to the warehouse. Spring calls close() when the container closes.
public class StockFeed implements AutoCloseable {

    public StockFeed() {
        System.out.println("  StockFeed: connected");
    }

    @Override
    public void close() {
        System.out.println("  StockFeed: disconnected");
    }
}
