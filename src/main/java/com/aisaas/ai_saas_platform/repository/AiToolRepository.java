package com.aisaas.ai_saas_platform.repository;

import com.aisaas.ai_saas_platform.entity.AiTool;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AiToolRepository extends JpaRepository<AiTool, Long> {

    Optional<AiTool> findByName(String name);

    boolean existsByName(String name);
}