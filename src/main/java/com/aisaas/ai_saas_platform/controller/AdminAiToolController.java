package com.aisaas.ai_saas_platform.controller;

import com.aisaas.ai_saas_platform.entity.AiTool;
import com.aisaas.ai_saas_platform.repository.AiToolRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/tools")
public class AdminAiToolController {

    private final AiToolRepository aiToolRepository;

    public AdminAiToolController(AiToolRepository aiToolRepository) {
        this.aiToolRepository = aiToolRepository;
    }

    @GetMapping
    public ResponseEntity<List<AiTool>> getAllTools() {
        return ResponseEntity.ok(
                aiToolRepository.findAll()
        );
    }

    @PostMapping
    public ResponseEntity<AiTool> addTool(
            @RequestBody AiTool aiTool) {

        return ResponseEntity.ok(
                aiToolRepository.save(aiTool)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<AiTool> updateTool(
            @PathVariable Long id,
            @RequestBody AiTool aiTool) {

        AiTool existingTool = aiToolRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("AI tool not found"));

        existingTool.setName(aiTool.getName());
        existingTool.setDescription(aiTool.getDescription());

        return ResponseEntity.ok(
                aiToolRepository.save(existingTool)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTool(
            @PathVariable Long id) {

        if (!aiToolRepository.existsById(id)) {
            throw new RuntimeException("AI tool not found");
        }

        aiToolRepository.deleteById(id);

        return ResponseEntity.ok(
                "AI tool deleted successfully"
        );
    }
}