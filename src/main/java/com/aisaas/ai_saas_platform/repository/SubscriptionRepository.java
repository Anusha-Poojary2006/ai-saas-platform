package com.aisaas.ai_saas_platform.repository;

import com.aisaas.ai_saas_platform.entity.Subscription;
import com.aisaas.ai_saas_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SubscriptionRepository
        extends JpaRepository<Subscription, Long> {

    Optional<Subscription> findByUser(User user);

    boolean existsByUser(User user);
}