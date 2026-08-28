package com.aisaas.ai_saas_platform.service;

import com.aisaas.ai_saas_platform.entity.ApiKey;
import com.aisaas.ai_saas_platform.entity.User;
import com.aisaas.ai_saas_platform.repository.ApiKeyRepository;
import com.aisaas.ai_saas_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApiKeyService {

    private final ApiKeyRepository apiKeyRepository;
    private final UserRepository userRepository;

    private final SecureRandom secureRandom =
            new SecureRandom();

    public ApiKeyService(
            ApiKeyRepository apiKeyRepository,
            UserRepository userRepository) {

        this.apiKeyRepository = apiKeyRepository;
        this.userRepository = userRepository;
    }
public ApiKey generateApiKey(String email) {

    User user = getUser(email);

    // Deactivate existing active keys
    List<ApiKey> existingKeys =
            apiKeyRepository.findByUserAndActiveTrue(user);

    for (ApiKey existingKey : existingKeys) {
        existingKey.setActive(false);
    }

    apiKeyRepository.saveAll(existingKeys);

    // Create new key
    ApiKey apiKey = new ApiKey();

    apiKey.setApiKey(createKey());
    apiKey.setCreatedAt(LocalDateTime.now());
    apiKey.setActive(true);
    apiKey.setUser(user);

    return apiKeyRepository.save(apiKey);
}

    public List<ApiKey> getApiKeys(String email) {

        User user = getUser(email);

        return apiKeyRepository
                .findByUser(user);
    }

    public ApiKey regenerateApiKey(
            Long id,
            String email) {

        User user = getUser(email);

        ApiKey apiKey =
                apiKeyRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "API key not found"));

        if (!apiKey.getUser()
                .getId()
                .equals(user.getId())) {

            throw new RuntimeException(
                    "You cannot modify another user's API key");
        }

        apiKey.setApiKey(createKey());
        apiKey.setCreatedAt(
                java.time.LocalDateTime.now()
        );
        apiKey.setActive(true);

        return apiKeyRepository.save(apiKey);
    }

    public void deleteApiKey(
            Long id,
            String email) {

        User user = getUser(email);

        ApiKey apiKey =
                apiKeyRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "API key not found"));

        if (!apiKey.getUser()
                .getId()
                .equals(user.getId())) {

            throw new RuntimeException(
                    "You cannot delete another user's API key");
        }

        apiKeyRepository.delete(apiKey);
    }

    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found"));
    }

    private String createKey() {

        String characters =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                        + "abcdefghijklmnopqrstuvwxyz"
                        + "0123456789";

        StringBuilder key = new StringBuilder("aisaas_");

        for (int i = 0; i < 40; i++) {

            int index =
                    secureRandom.nextInt(
                            characters.length());

            key.append(characters.charAt(index));
        }

        return key.toString();
    }
}