package com.example.shop;

import javax.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class PriceService {

    @PreAuthorize("hasRole('ADMIN')")
    public String raise() {
        return "raise";
    }

    @Secured("ROLE_ADMIN")
    public String lower() {
        return "lower";
    }

    @RolesAllowed("ADMIN")
    public String reset() {
        return "reset";
    }
}
