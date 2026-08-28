package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.AiRequest;
import com.aisaas.ai_saas_platform.repository.AiRequestRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/usage")
public class AdminUsageController {

    private final AiRequestRepository aiRequestRepository;

    public AdminUsageController(
            AiRequestRepository aiRequestRepository) {
        this.aiRequestRepository = aiRequestRepository;
    }

    @GetMapping
    public ResponseEntity<List<AiRequest>> getAllUsage() {

        return ResponseEntity.ok(
                aiRequestRepository.findAll()
        );
    }

    @GetMapping("/total")
    public ResponseEntity<Long> getTotalUsage() {

        return ResponseEntity.ok(
                aiRequestRepository.count()
        );
    }
}