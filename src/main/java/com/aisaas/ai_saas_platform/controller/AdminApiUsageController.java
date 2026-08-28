package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.AiRequest;
import com.aisaas.ai_saas_platform.repository.AiRequestRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/api-usage")
public class AdminApiUsageController {

    private final AiRequestRepository aiRequestRepository;

    public AdminApiUsageController(
            AiRequestRepository aiRequestRepository) {

        this.aiRequestRepository = aiRequestRepository;
    }

    @GetMapping
    public ResponseEntity<List<AiRequest>> getApiUsage() {

        return ResponseEntity.ok(
                aiRequestRepository.findAll()
        );
    }

    @GetMapping("/total")
    public ResponseEntity<Long> getTotalApiUsage() {

        return ResponseEntity.ok(
                aiRequestRepository.count()
        );
    }
}   