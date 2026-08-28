package com.aisaas.ai_saas_platform.service;

import com.aisaas.ai_saas_platform.dto.SignupRequest;
import com.aisaas.ai_saas_platform.entity.User;
import com.aisaas.ai_saas_platform.repository.SubscriptionPlanRepository;
import com.aisaas.ai_saas_platform.repository.SubscriptionRepository;
import com.aisaas.ai_saas_platform.repository.UserRepository;

import java.time.LocalDateTime;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.aisaas.ai_saas_platform.entity.Subscription;
import com.aisaas.ai_saas_platform.entity.SubscriptionPlan;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final SubscriptionRepository subscriptionRepository;
    private final SubscriptionPlanRepository planRepository;

    
public UserService(
        UserRepository userRepository,
        JwtService jwtService,
        SubscriptionRepository subscriptionRepository,
        SubscriptionPlanRepository planRepository) {

    this.userRepository = userRepository;
    this.passwordEncoder = new BCryptPasswordEncoder();
    this.jwtService = jwtService;
    this.subscriptionRepository = subscriptionRepository;
    this.planRepository = planRepository;
}
    public User signup(SignupRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(User.Role.USER);
        user.setStatus("ACTIVE");
        User savedUser = userRepository.save(user);

SubscriptionPlan freePlan =
        planRepository.findByName("Free")
                .orElseThrow(() ->
                        new RuntimeException(
                                "Free plan not found"));

Subscription subscription = new Subscription();

subscription.setUser(savedUser);
subscription.setPlan(freePlan);
subscription.setStatus("ACTIVE");
subscription.setStartDate(LocalDateTime.now());
subscription.setEndDate(null);

subscriptionRepository.save(subscription);

return savedUser;

        
    }

    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(
                password,
                user.getPassword())) {

            throw new RuntimeException("Invalid email or password");
        }

        if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
            throw new RuntimeException("User account is not active");
        }

        return jwtService.generateToken(user.getEmail());
    }
}