package com.example.risk.historical.advice;

import org.springframework.stereotype.Component;

@Component
public class DefaultRiskLevelPolicy implements RiskLevelPolicy {

    @Override
    public String classify(AssetRiskMetrics metrics) {
        if (Math.abs(metrics.varRate()) >= 0.05 || metrics.volatility() >= 0.035) {
            return "HIGH";
        }
        if (Math.abs(metrics.varRate()) >= 0.025 || metrics.volatility() >= 0.02) {
            return "MEDIUM";
        }
        return "LOW";
    }
}
