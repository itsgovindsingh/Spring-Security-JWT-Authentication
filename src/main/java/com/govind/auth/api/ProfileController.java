package com.govind.auth.api;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProfileController {
    @GetMapping("/profile")
    public ProfileResponse profile(Authentication authentication) {
        return new ProfileResponse(authentication.getName(), "Authenticated user profile");
    }

    @GetMapping("/admin/dashboard")
    public AdminResponse adminDashboard(Authentication authentication) {
        return new AdminResponse("Welcome to the admin dashboard", authentication.getName());
    }

    public record ProfileResponse(String email, String message) { }
    public record AdminResponse(String message, String requestedBy) { }
}
