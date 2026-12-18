package com.example.shop;

import java.security.Principal;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WhoController {

    @GetMapping("/whoami")              // permitAll in the chain
    public String whoami(Principal principal) {
        String fromParameter = "null";
        if (principal != null) {
            fromParameter = principal.getName();
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return "parameter " + fromParameter + ", context " + authentication.getName();
    }
}
