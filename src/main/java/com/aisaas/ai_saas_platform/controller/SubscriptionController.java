package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.Subscription;
import com.aisaas.ai_saas_platform.service.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(
            SubscriptionService subscriptionService) {

        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/subscribe")
    public ResponseEntity<Subscription> subscribe(
            @RequestParam String planName,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                subscriptionService.subscribe(
                        email,
                        planName
                )
        );
    }

    @PutMapping("/upgrade")
    public ResponseEntity<Subscription> upgrade(
            @RequestParam String planName,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                subscriptionService.upgrade(
                        email,
                        planName
                )
        );
    }

    @PutMapping("/downgrade")
    public ResponseEntity<Subscription> downgrade(
            @RequestParam String planName,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                subscriptionService.downgrade(
                        email,
                        planName
                )
        );
    }

    @PutMapping("/cancel")
    public ResponseEntity<Subscription> cancel(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                subscriptionService.cancel(email)
        );
    }

    @GetMapping("/current")
    public ResponseEntity<Subscription> getCurrentPlan(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                subscriptionService.getCurrentPlan(email)
        );
    }
}