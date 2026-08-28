package com.aisaas.ai_saas_platform.service;

import com.aisaas.ai_saas_platform.entity.SubscriptionPlan;
import com.aisaas.ai_saas_platform.repository.SubscriptionPlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionPlanService {

    private final SubscriptionPlanRepository planRepository;

    public SubscriptionPlanService(
            SubscriptionPlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<SubscriptionPlan> getAllPlans() {
        return planRepository.findAll();
    }

    public SubscriptionPlan getPlan(Long id) {

        return planRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Subscription plan not found"
                        ));
    }
}