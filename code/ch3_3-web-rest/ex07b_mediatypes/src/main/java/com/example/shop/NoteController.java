package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NoteController {

    @GetMapping(path = "/greeting", produces = "text/plain")
    public String greeting() {
        return "hello";
    }

    @PostMapping(path = "/notes", consumes = "text/plain")
    public String note(@RequestBody String note) {
        return "noted: " + note;
    }
}
