package com.example.risk.historical.advice;

import org.springframework.stereotype.Component;

@Component
public class DefaultStopLossGuidePolicy implements StopLossGuidePolicy {

    @Override
    public double calculate(AssetRiskMetrics metrics) {
        return Math.max(Math.min(metrics.varRate() * 1.15, -0.03), -0.15);
    }
}
