package com.example.demo.promptgenerationapplication.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PromptResponse {

    private UUID vulnerabilityUuid;

    private String generatedPrompt;

}