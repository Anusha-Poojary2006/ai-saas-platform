package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.AiRequest;
import com.aisaas.ai_saas_platform.service.AiRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
public class AiRequestController {

    private final AiRequestService aiRequestService;

    public AiRequestController(AiRequestService aiRequestService) {
        this.aiRequestService = aiRequestService;
    }

    @PostMapping("/request")
    public ResponseEntity<AiRequest> sendPrompt(
            @RequestParam String prompt,
            @RequestParam String toolUsed,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                aiRequestService.sendPrompt(
                        email,
                        prompt,
                        toolUsed
                )
        );
    }

    @GetMapping("/history")
    public ResponseEntity<List<AiRequest>> getHistory(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                aiRequestService.getHistory(email)
        );
    }

    @DeleteMapping("/history/{id}")
    public ResponseEntity<String> deleteHistory(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        aiRequestService.deleteHistory(id, email);

        return ResponseEntity.ok(
                "AI request history deleted successfully"
        );
    }

    @PutMapping("/favorite/{id}")
    public ResponseEntity<AiRequest> saveFavorite(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                aiRequestService.saveFavorite(
                        id,
                        email
                )
        );
    }

    @GetMapping("/favorites")
    public ResponseEntity<List<AiRequest>> getFavorites(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                aiRequestService.getFavorites(email)
        );
    }
}