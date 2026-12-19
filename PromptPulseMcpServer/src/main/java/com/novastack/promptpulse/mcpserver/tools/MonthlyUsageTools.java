
package com.novastack.promptpulse.mcpserver.tools;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import com.novastack.promptpulse.mcpserver.model.Engineer;
import com.novastack.promptpulse.mcpserver.model.UsageLog;
import com.novastack.promptpulse.mcpserver.repository.EngineerRepository;
import com.novastack.promptpulse.mcpserver.repository.UsageLogRepository;

@Service
public class MonthlyUsageTools {

    private final EngineerRepository engineerRepository;
    private final UsageLogRepository usageLogRepository;

    public MonthlyUsageTools(
            EngineerRepository engineerRepository,
            UsageLogRepository usageLogRepository) {

        this.engineerRepository = engineerRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @McpTool(
        name = "getMonthlyUsage",
        description = "Get the monthly token usage, monthly quota and remaining tokens of an engineer using their full name."
    )
    public String getMonthlyUsage(
            @McpToolParam(description = "Full name of the engineer")
            String fullName) {

        System.out.println(">>> OUTIL MCP APPELE : " + fullName);

        // Recherche de l'ingénieur
        Engineer engineer = engineerRepository
                .findByFullNameIgnoreCase(fullName)
                .orElse(null);

        if (engineer == null) {
            System.out.println(">>> INGENIEUR INTROUVABLE : " + fullName);
            return "Aucun ingénieur trouvé avec le nom : " + fullName;
        }

        // Début du mois actuel
        LocalDateTime startOfMonth = LocalDate.now()
                .with(TemporalAdjusters.firstDayOfMonth())
                .atStartOfDay();

        // Récupération des utilisations du mois
        List<UsageLog> usages = usageLogRepository
                .findByEngineerIdAndUsedAtGreaterThanEqual(
                        engineer.getId(),
                        startOfMonth
                );

        // Calcul du total des tokens
        long totalTokens = usages.stream()
                .mapToLong(usage ->
                        (long) usage.getInputTokens()
                        + usage.getOutputTokens())
                .sum();

        // Quota et tokens restants
        long quota = engineer.getMonthlyTokenLimit();
        long remaining = Math.max(0, quota - totalTokens);

        // Statut
        String status;

        if (totalTokens >= quota) {
            status = "Quota atteint";
        } else if (totalTokens >= quota * 0.8) {
            status = "Attention : quota presque atteint";
        } else {
            status = "Normal";
        }

        System.out.println(">>> RESULTAT MCP : " + totalTokens
                + " tokens utilisés sur " + quota);

        return "Résultats pour " + engineer.getFullName()
                + " :\n"
                + "Tokens utilisés ce mois-ci : " + totalTokens
                + "\nQuota mensuel : " + quota
                + "\nTokens restants : " + remaining
                + "\nStatut : " + status;
    }
}
