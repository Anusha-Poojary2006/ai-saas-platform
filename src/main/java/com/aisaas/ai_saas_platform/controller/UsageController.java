package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.service.UsageService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/usage")
public class UsageController {

    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Long>> getUsage(
            Authentication authentication) {

        String email = authentication.getName();

        Map<String, Long> usage = new HashMap<>();

        usage.put(
                "dailyUsage",
                usageService.getDailyUsage(email)
        );

        usage.put(
                "monthlyUsage",
                usageService.getMonthlyUsage(email)
        );

        usage.put(
                "remainingRequests",
                usageService.getRemainingRequests(email)
        );

        return ResponseEntity.ok(usage);
    }
}