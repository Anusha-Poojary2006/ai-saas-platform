package com.aisaas.ai_saas_platform.config;

import com.aisaas.ai_saas_platform.entity.AiTool;
import com.aisaas.ai_saas_platform.repository.AiToolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiToolDataInitializer {

    @Bean
    CommandLineRunner initializeAiTools(
            AiToolRepository repository) {

        return args -> {

            createTool(
                    repository,
                    "Chat",
                    "General purpose AI chat"
            );

            createTool(
                    repository,
                    "Code Generator",
                    "Generate and explain programming code"
            );

            createTool(
                    repository,
                    "Text Summarizer",
                    "Summarize long text into concise content"
            );

            createTool(
                    repository,
                    "Image Prompt Generator",
                    "Generate prompts for AI image generation"
            );

            createTool(
                    repository,
                    "Email Writer",
                    "Create professional email content"
            );
        };
    }

    private void createTool(
            AiToolRepository repository,
            String name,
            String description) {

        if (!repository.existsByName(name)) {

            AiTool tool = new AiTool();

            tool.setName(name);
            tool.setDescription(description);
            tool.setActive(true);

            repository.save(tool);
        }
    }
}