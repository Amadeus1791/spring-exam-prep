package com.example.shop;

import java.util.ArrayList;
import java.util.List;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final List<String> saved = new ArrayList<>();
    @PostAuthorize(
            "returnObject.owner == authentication.name")
    public Booking book(String owner) {
        saved.add(owner);
        return new Booking(owner);
    }

    public int count() {
        return saved.size();
    }
}
