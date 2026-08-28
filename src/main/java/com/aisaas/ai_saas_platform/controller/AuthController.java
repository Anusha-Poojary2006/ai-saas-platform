package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.dto.LoginRequest;
import com.aisaas.ai_saas_platform.dto.SignupRequest;
import com.aisaas.ai_saas_platform.entity.User;
import com.aisaas.ai_saas_platform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> signup(
            @Valid @RequestBody SignupRequest request) {

        User user = userService.signup(request);

        return ResponseEntity.ok(user);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @Valid @RequestBody LoginRequest request) {

        String token = userService.login(
                request.getEmail(),
                request.getPassword()
        );

        return ResponseEntity.ok(token);
    }
}