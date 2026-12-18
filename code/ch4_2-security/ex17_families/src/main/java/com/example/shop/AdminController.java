package com.example.shop;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    private final AdminService service;

    public AdminController(AdminService service) {
        this.service = service;
    }

    @GetMapping("/pre")
    public String pre() {
        return service.pre();
    }

    @GetMapping("/secured-full")
    public String securedFull() {
        return service.securedFull();
    }

    @GetMapping("/secured-short")
    public String securedShort() {
        return service.securedShort();
    }

    @GetMapping("/roles-allowed")
    public String rolesAllowed() {
        return service.rolesAllowed();
    }
}
