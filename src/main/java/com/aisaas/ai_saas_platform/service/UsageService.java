package com.aisaas.ai_saas_platform.service;

import com.aisaas.ai_saas_platform.entity.Subscription;
import com.aisaas.ai_saas_platform.entity.User;
import com.aisaas.ai_saas_platform.repository.AiRequestRepository;
import com.aisaas.ai_saas_platform.repository.SubscriptionRepository;
import com.aisaas.ai_saas_platform.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class UsageService {

    private final AiRequestRepository aiRequestRepository;
    private final UserRepository userRepository;
    private final SubscriptionRepository subscriptionRepository;

    public UsageService(
            AiRequestRepository aiRequestRepository,
            UserRepository userRepository,
            SubscriptionRepository subscriptionRepository) {

        this.aiRequestRepository = aiRequestRepository;
        this.userRepository = userRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    public long getDailyUsage(String email) {

        User user = getUser(email);

        LocalDateTime startOfDay =
                LocalDate.now().atStartOfDay();

        LocalDateTime endOfDay =
                LocalDate.now()
                        .plusDays(1)
                        .atStartOfDay();

        return aiRequestRepository
                .findByUserOrderByCreatedAtDesc(user)
                .stream()
                .filter(request ->
                        !request.getCreatedAt()
                                .isBefore(startOfDay)
                                &&
                        request.getCreatedAt()
                                .isBefore(endOfDay))
                .count();
    }

    public long getMonthlyUsage(String email) {

        User user = getUser(email);

        LocalDate firstDay =
                LocalDate.now()
                        .withDayOfMonth(1);

        LocalDateTime startOfMonth =
                firstDay.atStartOfDay();

        LocalDateTime startOfNextMonth =
                firstDay.plusMonths(1)
                        .atStartOfDay();

        return aiRequestRepository
                .findByUserOrderByCreatedAtDesc(user)
                .stream()
                .filter(request ->
                        !request.getCreatedAt()
                                .isBefore(startOfMonth)
                                &&
                        request.getCreatedAt()
                                .isBefore(startOfNextMonth))
                .count();
    }

    public long getDailyLimit(String email) {

        User user = getUser(email);

        Subscription subscription =
                subscriptionRepository
                        .findByUser(user)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No subscription found"));

        Integer limit =
                subscription.getPlan()
                        .getDailyRequestsLimit();

        if (limit == null || limit < 0) {
            return -1;
        }

        return limit;
    }

    public long getRemainingRequests(String email) {

        long limit = getDailyLimit(email);

        if (limit < 0) {
            return -1;
        }

        long usage = getDailyUsage(email);

        return Math.max(0, limit - usage);
    }

    public boolean canMakeRequest(String email) {

        long limit = getDailyLimit(email);

        if (limit < 0) {
            return true;
        }

        return getDailyUsage(email) < limit;
    }

    private User getUser(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));
    }
}