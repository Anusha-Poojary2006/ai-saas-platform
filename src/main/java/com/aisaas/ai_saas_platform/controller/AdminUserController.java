package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.User;
import com.aisaas.ai_saas_platform.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserRepository userRepository;

    public AdminUserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity.ok(
                userRepository.findAll()
        );
    }

    @PutMapping("/{id}/block")
    public ResponseEntity<String> blockUser(
            @PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setBlocked(true);
        userRepository.save(user);

        return ResponseEntity.ok(
                "User blocked successfully"
        );
    }

    @PutMapping("/{id}/unblock")
    public ResponseEntity<String> unblockUser(
            @PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        user.setBlocked(false);
        userRepository.save(user);

        return ResponseEntity.ok(
                "User unblocked successfully"
        );
    }
}