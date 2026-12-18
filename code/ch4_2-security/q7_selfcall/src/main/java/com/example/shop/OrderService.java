package com.example.shop;

import java.util.ArrayList;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final List<Long> cancelled = new ArrayList<>();

    @PreAuthorize("hasRole('ADMIN')")
    public void cancel(long id) {
        cancelled.add(id);
    }

    public void cancelAll() {
        cancel(1);
        cancel(2);
    }

    public int count() {
        return cancelled.size();
    }
}
