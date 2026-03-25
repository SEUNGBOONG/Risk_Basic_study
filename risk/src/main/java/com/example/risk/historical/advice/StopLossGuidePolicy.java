package com.example.risk.historical.advice;

public interface StopLossGuidePolicy {

    double calculate(AssetRiskMetrics metrics);
}
