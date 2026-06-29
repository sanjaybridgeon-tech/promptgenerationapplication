package com.example.demo.promptgenerationapplication.controller;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.promptgenerationapplication.dto.PromptResponse;
import com.example.demo.promptgenerationapplication.dto.VulnerabilitySearchRequest;
import com.example.demo.promptgenerationapplication.entity.Vulnerability;
import com.example.demo.promptgenerationapplication.service.PromptGenerationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/prompts")
@RequiredArgsConstructor
public class PromptController {

    private final PromptGenerationService promptGenerationService;

    @GetMapping("/{uuid}")
    public PromptResponse generatePrompt(@PathVariable UUID uuid) {

        return promptGenerationService.generatePrompt(uuid);
    }

    @GetMapping
    public ResponseEntity<Page<Vulnerability>> getVulnerabilities(
            @Valid VulnerabilitySearchRequest request) {

        return ResponseEntity.ok(
                promptGenerationService.getVulnerabilities(
                        request.getTitle(),
                        request.getSeverity(),
                        request.getPage(),
                        request.getSize()
                )
        );
    }
}