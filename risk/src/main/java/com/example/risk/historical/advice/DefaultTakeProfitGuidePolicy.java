package com.example.risk.historical.advice;

import org.springframework.stereotype.Component;

@Component
public class DefaultTakeProfitGuidePolicy implements TakeProfitGuidePolicy {

    @Override
    public double calculate(AssetRiskMetrics metrics) {
        return Math.max(
                Math.max(Math.abs(metrics.varRate()) * 1.8, Math.abs(metrics.expectedShortfallRate()) * 1.4),
                0.08
        );
    }
}
