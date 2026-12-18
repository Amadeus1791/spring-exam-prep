package com.example.shop;

import org.springframework.stereotype.Service;

@Service
public class BookingService {

    public String bookings(String owner) {
        return "bookings of " + owner;
    }
}
