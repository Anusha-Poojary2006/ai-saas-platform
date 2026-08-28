package com.aisaas.ai_saas_platform.service;

import com.aisaas.ai_saas_platform.entity.AiRequest;
import com.aisaas.ai_saas_platform.entity.User;
import com.aisaas.ai_saas_platform.repository.AiRequestRepository;
import com.aisaas.ai_saas_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AiRequestService {

    private final AiRequestRepository aiRequestRepository;
    private final UserRepository userRepository;
    private final UsageService usageService;

    public AiRequestService(
            AiRequestRepository aiRequestRepository,
            UserRepository userRepository,
            UsageService usageService  ) {

        this.aiRequestRepository = aiRequestRepository;
        this.userRepository = userRepository;
        this.usageService=usageService;
    }

    public AiRequest sendPrompt(
            String email,
            String prompt,
            String toolUsed) {

        if (!usageService.canMakeRequest(email)) {
    throw new RuntimeException(
            "Daily AI request limit exceeded"
    );
}
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        AiRequest request = new AiRequest();

        request.setPrompt(prompt);

        request.setResponse(
                "Mock AI Response: This is a sample response generated for your prompt."
        );

        request.setToolUsed(toolUsed);

        request.setTokensUsed(
                prompt == null ? 0 : prompt.length()
        );

        request.setCreatedAt(LocalDateTime.now());

        request.setUser(user);

        request.setFavorite(false);

        return aiRequestRepository.save(request);
    }

    public List<AiRequest> getHistory(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return aiRequestRepository
                .findByUserOrderByCreatedAtDesc(user);
    }

    public void deleteHistory(
            Long requestId,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        AiRequest request = aiRequestRepository
                .findById(requestId)
                .orElseThrow(() ->
                        new RuntimeException("AI request not found"));

        if (!request.getUser().getId().equals(user.getId())) {
            throw new RuntimeException(
                    "You cannot delete another user's request"
            );
        }

        aiRequestRepository.delete(request);
    }

    public AiRequest saveFavorite(
            Long requestId,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        AiRequest request = aiRequestRepository
                .findById(requestId)
                .orElseThrow(() ->
                        new RuntimeException("AI request not found"));

        if (!request.getUser().getId().equals(user.getId())) {
            throw new RuntimeException(
                    "You cannot modify another user's request"
            );
        }

        request.setFavorite(true);

        return aiRequestRepository.save(request);
    }

    public List<AiRequest> getFavorites(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        return aiRequestRepository
                .findByUserAndFavoriteTrueOrderByCreatedAtDesc(user);
    }
}