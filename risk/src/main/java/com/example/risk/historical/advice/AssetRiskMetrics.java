package com.example.risk.historical.advice;

public record AssetRiskMetrics(
        double varRate,
        double expectedShortfallRate,
        double volatility
) {
}
