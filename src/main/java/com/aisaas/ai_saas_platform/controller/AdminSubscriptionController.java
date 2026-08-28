package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.Subscription;
import com.aisaas.ai_saas_platform.repository.SubscriptionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/subscriptions")
public class AdminSubscriptionController {

    private final SubscriptionRepository subscriptionRepository;

    public AdminSubscriptionController(
            SubscriptionRepository subscriptionRepository) {

        this.subscriptionRepository = subscriptionRepository;
    }

    @GetMapping
    public ResponseEntity<List<Subscription>> getAllSubscriptions() {

        return ResponseEntity.ok(
                subscriptionRepository.findAll()
        );
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Subscription> cancelSubscription(
            @PathVariable Long id) {

        Subscription subscription =
                subscriptionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Subscription not found"
                                ));

        subscription.setStatus("CANCELLED");

        return ResponseEntity.ok(
                subscriptionRepository.save(subscription)
        );
    }
}