package com.example.demo.promptgenerationapplication.service;

import java.util.Map;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.promptgenerationapplication.dto.PromptResponse;
import com.example.demo.promptgenerationapplication.entity.PromptTemplate;
import com.example.demo.promptgenerationapplication.entity.Vulnerability;
import com.example.demo.promptgenerationapplication.repository.PromptTemplateRepository;
import com.example.demo.promptgenerationapplication.repository.VulnerabilityRepository;
import com.example.demo.promptgenerationapplication.util.TemplateEngine;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PromptGenerationService {

    private final VulnerabilityRepository vulnerabilityRepository;
    private final PromptTemplateRepository promptTemplateRepository;

    public PromptResponse generatePrompt(UUID uuid) {

        Vulnerability vulnerability = vulnerabilityRepository.findByUuid(uuid)
                .orElseThrow(() -> new RuntimeException("Vulnerability not found"));

        PromptTemplate template = promptTemplateRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Prompt template not found"));

        Map<String, String> placeholders = Map.of(
                "vulnerability", vulnerability.getVulnerabilityName(),
                "language", vulnerability.getLanguage(),
                "framework", vulnerability.getFramework(),
                "severity", vulnerability.getSeverity(),
                "description", vulnerability.getDescription(),
                "code", vulnerability.getVulnerableCode());

        String generatedPrompt = TemplateEngine.process(
                template.getPromptTemplate(),
                placeholders);

        return new PromptResponse(
                vulnerability.getUuid(),
                generatedPrompt
        );
    }

    public Page<Vulnerability> getVulnerabilities(
            String title,
            String severity,
            int page,
            int size) {

        Pageable pageable = PageRequest.of(page, size);

        return vulnerabilityRepository.findByFilters(
                title,
                severity,
                pageable
        );
    }
}