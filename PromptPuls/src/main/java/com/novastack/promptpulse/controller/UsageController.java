
package com.novastack.promptpulse.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.novastack.promptpulse.dto.UsageRequest;
import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.service.UsageService;
import com.novastack.promptpulse.model.UsageLog;

@RestController
public class UsageController {

    private final UsageService usageService;

    public UsageController(UsageService usageService) {
        this.usageService = usageService;
    }

    // Afficher toutes les utilisations
    @GetMapping("/api/usages")
    public List<UsageResponse> getAllUsages() {
        return usageService.getAllUsages();
    }

    // Consulter le quota mensuel d'un ingénieur
    @GetMapping("/api/engineers/{id}/quota")
    public QuotaResponse getEngineerQuota(@PathVariable Long id) {
        return usageService.getEngineerQuota(id);
    }

    // Enregistrer une nouvelle utilisation
    @PostMapping("/api/usages")
    public ResponseEntity<UsageResponse> createUsage(
            @RequestBody UsageRequest request) {

        UsageLog savedUsage = usageService.recordUsage(
                request.getEngineerId(),
                request.getModelId(),
                request.getInputTokens(),
                request.getOutputTokens(),
                request.getPurpose()
        );

        UsageResponse response = new UsageResponse(
                savedUsage.getId(),
                savedUsage.getEngineer().getFullName(),
                savedUsage.getModel().getModelName(),
                savedUsage.getInputTokens(),
                savedUsage.getOutputTokens(),
                savedUsage.getPurpose(),
                savedUsage.getUsedAt()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}
