package com.example.shop;

import javax.annotation.security.RolesAllowed;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @PreAuthorize("hasRole('ADMIN')")
    public String pre() {
        return "pre";
    }

    @Secured("ROLE_ADMIN")
    public String securedFull() {
        return "secured ROLE_ADMIN";
    }

    @Secured("ADMIN")
    public String securedShort() {
        return "secured ADMIN";
    }

    @RolesAllowed("ADMIN")
    public String rolesAllowed() {
        return "rolesAllowed";
    }
}
