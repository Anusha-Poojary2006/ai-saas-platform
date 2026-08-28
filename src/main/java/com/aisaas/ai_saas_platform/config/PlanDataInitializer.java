package com.aisaas.ai_saas_platform.config;

import com.aisaas.ai_saas_platform.entity.SubscriptionPlan;
import com.aisaas.ai_saas_platform.repository.SubscriptionPlanRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PlanDataInitializer {

    @Bean
    CommandLineRunner initializePlans(
            SubscriptionPlanRepository repository) {

        return args -> {

            createPlan(
                    repository,
                    "Free",
                    0.0,
                    20,
                    "GPT-3.5",
                    5,
                    "Basic AI tools"
            );

            createPlan(
                    repository,
                    "Starter",
                    9.99,
                    200,
                    "GPT-4",
                    20,
                    "More AI tools"
            );

            createPlan(
                    repository,
                    "Pro",
                    29.99,
                    -1,
                    "GPT-4, Image Generation",
                    50,
                    "Unlimited AI access"
            );

            createPlan(
                    repository,
                    "Enterprise",
                    99.99,
                    -1,
                    "GPT-4, Image Generation",
                    100,
                    "Team Access, Priority Processing"
            );
        };
    }

    private void createPlan(
            SubscriptionPlanRepository repository,
            String name,
            Double monthlyPrice,
            Integer dailyRequestsLimit,
            String availableAiModels,
            Integer fileUploadLimit,
            String features) {

        if (!repository.existsByName(name)) {

            SubscriptionPlan plan = new SubscriptionPlan();

            plan.setName(name);
            plan.setMonthlyPrice(monthlyPrice);
            plan.setDailyRequestsLimit(dailyRequestsLimit);
            plan.setAvailableAiModels(availableAiModels);
            plan.setFileUploadLimit(fileUploadLimit);
            plan.setFeatures(features);
            plan.setActive(true);

            repository.save(plan);
        }
    }
}