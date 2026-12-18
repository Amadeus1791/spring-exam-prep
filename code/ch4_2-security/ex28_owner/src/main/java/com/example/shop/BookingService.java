package com.example.shop;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @PreAuthorize("#owner == authentication.name")
    public String bookings(String owner) {
        return "bookings of " + owner;
    }
}
