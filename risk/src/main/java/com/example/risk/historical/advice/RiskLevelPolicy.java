package com.example.risk.historical.advice;

public interface RiskLevelPolicy {

    String classify(AssetRiskMetrics metrics);
}
