package com.example.risk.historical.advice;

public interface TakeProfitGuidePolicy {

    double calculate(AssetRiskMetrics metrics);
}
