package com.aisaas.ai_saas_platform.repository;

import com.aisaas.ai_saas_platform.entity.AiRequest;
import com.aisaas.ai_saas_platform.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AiRequestRepository
        extends JpaRepository<AiRequest, Long> {

    List<AiRequest> findByUserOrderByCreatedAtDesc(User user);

    List<AiRequest> findByUserAndFavoriteTrueOrderByCreatedAtDesc(
            User user
    );
}