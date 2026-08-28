package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.SubscriptionPlan;
import com.aisaas.ai_saas_platform.service.SubscriptionPlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class SubscriptionPlanController {

    private final SubscriptionPlanService planService;

    public SubscriptionPlanController(
            SubscriptionPlanService planService) {
        this.planService = planService;
    }

    @GetMapping
    public ResponseEntity<List<SubscriptionPlan>> getAllPlans() {

        return ResponseEntity.ok(
                planService.getAllPlans()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubscriptionPlan> getPlan(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                planService.getPlan(id)
        );
    }
}