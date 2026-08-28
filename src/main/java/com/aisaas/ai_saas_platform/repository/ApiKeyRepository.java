package com.aisaas.ai_saas_platform.repository;

import com.aisaas.ai_saas_platform.entity.ApiKey;
import com.aisaas.ai_saas_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApiKeyRepository
        extends JpaRepository<ApiKey, Long> {

    List<ApiKey> findByUser(User user);

    Optional<ApiKey> findByApiKey(String apiKey);

    List<ApiKey> findByUserAndActiveTrue(User user);
}