package com.aisaas.ai_saas_platform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "subscription_plans")
@Getter
@Setter
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private Double monthlyPrice;

    @Column(nullable = false)
    private Integer dailyRequestsLimit;

    @Column(nullable = false)
    private String availableAiModels;

    @Column(nullable = false)
    private Integer fileUploadLimit;

    @Column(columnDefinition = "TEXT")
    private String features;

    @Column(nullable = false)
    private Boolean active = true;
}