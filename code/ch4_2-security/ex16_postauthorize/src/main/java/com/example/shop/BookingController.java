package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping("/book/{owner}")
    public String book(@PathVariable String owner) {
        return "booked for " + service.book(owner).getOwner();
    }

    @GetMapping("/count")
    public String count() {
        return service.count() + " saved";
    }
}
