package com.aisaas.ai_saas_platform.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public Map<String, Object> dashboard() {

        return Map.of(
                "message", "Admin dashboard",
                "status", "active"
        );
    }
    @GetMapping("/users")
@PreAuthorize("hasRole('ADMIN')")
public Map<String, Object> users() {

    return Map.of(
            "message", "User management endpoint",
            "status", "active"
    );
}
@GetMapping("/subscriptions")
@PreAuthorize("hasRole('ADMIN')")
public Map<String, Object> subscriptions() {

    return Map.of(
            "message", "Subscription management endpoint",
            "status", "active"
    );
}
@GetMapping("/ai-tools")
@PreAuthorize("hasRole('ADMIN')")
public Map<String, Object> aiTools() {

    return Map.of(
            "message", "AI tools management endpoint",
            "status", "active"
    );
}
}