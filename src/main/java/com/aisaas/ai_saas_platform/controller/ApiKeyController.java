package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.ApiKey;
import com.aisaas.ai_saas_platform.service.ApiKeyService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keys")
public class ApiKeyController {

    private final ApiKeyService apiKeyService;

    public ApiKeyController(ApiKeyService apiKeyService) {
        this.apiKeyService = apiKeyService;
    }

    @PostMapping("/generate")
    public ResponseEntity<ApiKey> generateApiKey(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                apiKeyService.generateApiKey(email)
        );
    }

        @PostMapping("/regenerate/{id}")
    public ResponseEntity<ApiKey> regenerateApiKey(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
            apiKeyService.regenerateApiKey(id, email)
        );
    }

    @GetMapping
        public ResponseEntity<List<ApiKey>> getApiKeys(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
            apiKeyService.getApiKeys(email)
        );
    }

        @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApiKey(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        apiKeyService.deleteApiKey(id, email);

        return ResponseEntity.ok(
                "API key deleted successfully"
        );
    }
}