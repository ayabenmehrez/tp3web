
package com.novastack.promptpulse.mcpserver.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

@Entity
@Table(name = "usage_logs")
public class UsageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "input_tokens")
    private Long inputTokens;

    @Column(name = "output_tokens")
    private Long outputTokens;

    private String purpose;

    @Column(name = "used_at")
    private LocalDateTime usedAt;

    @Column(name = "engineer_id")
    private Long engineerId;

    @Column(name = "model_id")
    private Long modelId;

    public UsageLog() {
    }

    public Long getId() {
        return id;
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

    public Long getEngineerId() {
        return engineerId;
    }

    public Long getModelId() {
        return modelId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setInputTokens(Long inputTokens) {
        this.inputTokens = inputTokens;
    }

    public void setOutputTokens(Long outputTokens) {
        this.outputTokens = outputTokens;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public void setUsedAt(LocalDateTime usedAt) {
        this.usedAt = usedAt;
    }

    public void setEngineerId(Long engineerId) {
        this.engineerId = engineerId;
    }

    public void setModelId(Long modelId) {
        this.modelId = modelId;
    }
}
