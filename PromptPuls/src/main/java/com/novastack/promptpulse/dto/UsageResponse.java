
package com.novastack.promptpulse.dto;

import java.time.LocalDateTime;

public class UsageResponse {

    private Long id;
    private String engineerName;
    private String modelName;
    private Long inputTokens;
    private Long outputTokens;
    private String purpose;
    private LocalDateTime usedAt;

    public UsageResponse(Long id, String engineerName,
                         String modelName, Long inputTokens,
                         Long outputTokens, String purpose,
                         LocalDateTime usedAt) {

        this.id = id;
        this.engineerName = engineerName;
        this.modelName = modelName;
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.purpose = purpose;
        this.usedAt = usedAt;
    }

    public Long getId() {
        return id;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public String getModelName() {
        return modelName;
    }

    public Long getInputTokens() {
        return inputTokens;
    }

    public Long getOutputTokens() {
        return outputTokens;
    }

    public String getPurpose() {
        return purpose;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }
}
