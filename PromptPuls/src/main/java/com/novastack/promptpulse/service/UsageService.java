
package com.novastack.promptpulse.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.exception.NotFoundException;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;

@Service
public class UsageService {

    private final EngineerRepository engineerRepository;
    private final LlmModelRepository llmModelRepository;
    private final UsageLogRepository usageLogRepository;

    public UsageService(
            EngineerRepository engineerRepository,
            LlmModelRepository llmModelRepository,
            UsageLogRepository usageLogRepository) {

        this.engineerRepository = engineerRepository;
        this.llmModelRepository = llmModelRepository;
        this.usageLogRepository = usageLogRepository;
    }

    // Récupérer toutes les utilisations
    public List<UsageResponse> getAllUsages() {

        return usageLogRepository.findAll()
                .stream()
                .map(usage -> new UsageResponse(
                        usage.getId(),
                        usage.getEngineer().getFullName(),
                        usage.getModel().getModelName(),
                        usage.getInputTokens(),
                        usage.getOutputTokens(),
                        usage.getPurpose(),
                        usage.getUsedAt()
                ))
                .toList();
    }

    // Enregistrer une nouvelle utilisation
    @Transactional
    public UsageLog recordUsage(
            Long engineerId,
            Long modelId,
            Long inputTokens,
            Long outputTokens,
            String purpose) {

        // Vérifier les données reçues
        if (engineerId == null || modelId == null
                || inputTokens == null || outputTokens == null
                || inputTokens < 0 || outputTokens < 0
                || purpose == null || purpose.isBlank()) {

            throw new IllegalArgumentException("Invalid usage data.");
        }

        // Vérifier l'existence de l'ingénieur
        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() ->
                        new NotFoundException("Engineer not found."));

        // Vérifier l'existence du modèle
        LlmModel model = llmModelRepository.findById(modelId)
                .orElseThrow(() ->
                        new NotFoundException("Model not found."));

        // Vérifier que les deux sont actifs
        if (!engineer.isActive() || !model.isActive()) {
            throw new IllegalArgumentException(
                    "Engineer or model is not active.");
        }

        // Créer l'utilisation
        UsageLog usage = new UsageLog(
                engineer,
                model,
                inputTokens,
                outputTokens,
                purpose,
                LocalDateTime.now()
        );

        // Enregistrer dans la base de données
        return usageLogRepository.save(usage);
    }

    // Calculer le quota mensuel d'un ingénieur
    public QuotaResponse getEngineerQuota(Long engineerId) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() ->
                        new NotFoundException("Engineer not found."));

        LocalDateTime startOfMonth = LocalDate.now()
                .withDayOfMonth(1)
                .atStartOfDay();

        List<UsageLog> usages = usageLogRepository.findAll()
                .stream()
                .filter(usage -> Objects.equals(
                        usage.getEngineer().getId(), engineerId))
                .filter(usage -> !usage.getUsedAt().isBefore(startOfMonth))
                .toList();

        Long consumedTokens = usages.stream()
                .mapToLong(usage ->
                        usage.getInputTokens() + usage.getOutputTokens())
                .sum();

        Long monthlyTokenLimit = engineer.getMonthlyTokenLimit();

        Long remainingTokens = monthlyTokenLimit - consumedTokens;

        double usagePercentage = monthlyTokenLimit > 0
                ? (double) consumedTokens / monthlyTokenLimit * 100
                : 0;

        String status;

        if (usagePercentage >= 100) {
            status = "Quota reached";
        } else if (usagePercentage >= 80) {
            status = "Near limit";
        } else {
            status = "Normal";
        }

        return new QuotaResponse(
                engineer.getId(),
                engineer.getFullName(),
                monthlyTokenLimit,
                consumedTokens,
                remainingTokens,
                usagePercentage,
                status
        );
    }
}
