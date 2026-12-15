package com.example.shop;

import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** The other service: units in stock per product. Runs in the same application for the examples. */
@RestController
@RequestMapping("/stock")
public class StockController {

    private final Map<Long, Integer> units = new HashMap<>();
    private final List<Reservation> reservations = new ArrayList<>();

    public StockController() {
        units.put(1L, 12);
        units.put(2L, 3);
        units.put(3L, 0);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Integer> units(@PathVariable long id) {
        Integer count = units.get(id);
        if (count == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(count);
    }

    @GetMapping("/broken")
    public Integer broken() {
        throw new IllegalStateException("database down");
    }

    @PostMapping("/reservations")
    public ResponseEntity<String> reserve(@RequestBody Reservation reservation) {
        reservations.add(reservation);
        URI location = URI.create("/stock/reservations/7");
        return ResponseEntity.created(location).body("reserved " + reservation.units() + " of " + reservation.productId());
    }

    @GetMapping("/reservations")
    public List<Reservation> reservations() {
        return reservations;
    }

    @PutMapping("/{id}")
    public void set(@PathVariable long id, @RequestBody int count) {
        units.put(id, count);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable long id) {
        units.remove(id);
    }
}
