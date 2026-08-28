package com.aisaas.ai_saas_platform.service;

import com.aisaas.ai_saas_platform.entity.Subscription;
import com.aisaas.ai_saas_platform.entity.SubscriptionPlan;
import com.aisaas.ai_saas_platform.entity.User;
import com.aisaas.ai_saas_platform.repository.SubscriptionPlanRepository;
import com.aisaas.ai_saas_platform.repository.SubscriptionRepository;
import com.aisaas.ai_saas_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final SubscriptionPlanRepository planRepository;
    private final UserRepository userRepository;

    public SubscriptionService(
            SubscriptionRepository subscriptionRepository,
            SubscriptionPlanRepository planRepository,
            UserRepository userRepository) {

        this.subscriptionRepository = subscriptionRepository;
        this.planRepository = planRepository;
        this.userRepository = userRepository;
    }

    public Subscription subscribe(
            String email,
            String planName) {

        User user = getUser(email);
        SubscriptionPlan plan = getPlan(planName);

        Subscription subscription =
                subscriptionRepository.findByUser(user)
                        .orElseGet(Subscription::new);

        subscription.setUser(user);
        subscription.setPlan(plan);
        subscription.setStatus("ACTIVE");
        subscription.setStartDate(LocalDateTime.now());
        subscription.setEndDate(null);

        return subscriptionRepository.save(subscription);
    }

    public Subscription upgrade(
            String email,
            String planName) {

        return changePlan(email, planName);
    }

    public Subscription downgrade(
            String email,
            String planName) {

        return changePlan(email, planName);
    }

    public Subscription cancel(String email) {

        User user = getUser(email);

        Subscription subscription =
                subscriptionRepository.findByUser(user)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No active subscription found"
                                ));

        subscription.setStatus("CANCELLED");
        subscription.setEndDate(LocalDateTime.now());

        return subscriptionRepository.save(subscription);
    }

    public Subscription getCurrentPlan(String email) {

        User user = getUser(email);

        return subscriptionRepository.findByUser(user)
                .orElseThrow(() ->
                        new RuntimeException(
                                "No subscription found"
                        ));
    }

    private Subscription changePlan(
            String email,
            String planName) {

        User user = getUser(email);
        SubscriptionPlan plan = getPlan(planName);

        Subscription subscription =
                subscriptionRepository.findByUser(user)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No subscription found"
                                ));

        if ("CANCELLED".equals(subscription.getStatus())) {
            throw new RuntimeException(
                    "Subscription is cancelled"
            );
        }

        subscription.setPlan(plan);

        return subscriptionRepository.save(subscription);
    }

    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"
                        ));
    }

    private SubscriptionPlan getPlan(String planName) {

        return planRepository.findByName(planName)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Subscription plan not found: "
                                        + planName
                        ));
    }
}