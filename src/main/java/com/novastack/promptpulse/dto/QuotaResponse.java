package com.novastack.promptpulse.dto;

public class QuotaResponse {

    private Long engineerId;
    private String engineerName;
    private Long monthlyTokenLimit;
    private Long consumedTokens;
    private Long remainingTokens;
    private double usagePercentage;
    private String status;

    public QuotaResponse(Long engineerId, String engineerName,
            Long monthlyTokenLimit, Long consumedTokens,
            Long remainingTokens, double usagePercentage,
            String status) {

        this.engineerId = engineerId;
        this.engineerName = engineerName;
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.consumedTokens = consumedTokens;
        this.remainingTokens = remainingTokens;
        this.usagePercentage = usagePercentage;
        this.status = status;
    }

    public Long getEngineerId() {
        return engineerId;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public Long getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public Long getConsumedTokens() {
        return consumedTokens;
    }

    public Long getRemainingTokens() {
        return remainingTokens;
    }

    public double getUsagePercentage() {
        return usagePercentage;
    }

    public String getStatus() {
        return status;
    }
}