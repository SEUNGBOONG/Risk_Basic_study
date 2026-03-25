package com.example.risk.historical.advice;

import com.example.risk.historical.domain.Asset;
import com.example.risk.historical.domain.Portfolio;
import com.example.risk.historical.domain.RiskModelType;
import com.example.risk.historical.service.RiskModelFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class RiskStatisticsCalculator {

    private final RiskModelFactory riskModelFactory;

    public RiskStatisticsCalculator(RiskModelFactory riskModelFactory) {
        this.riskModelFactory = riskModelFactory;
    }

    public AssetRiskMetrics calculateAssetMetrics(double[] returns, double confidenceLevel) {
        double[] sorted = Arrays.copyOf(returns, returns.length);
        Arrays.sort(sorted);

        int index = (int) ((1 - confidenceLevel) * sorted.length);
        index = Math.max(0, Math.min(index, sorted.length - 1));

        double varRate = Math.min(sorted[index], 0.0);

        double sum = 0.0;
        for (int i = 0; i <= index; i++) {
            sum += sorted[i];
        }

        double expectedShortfallRate = Math.min(sum / (index + 1), 0.0);
        double mean = Arrays.stream(returns).average().orElse(0.0);
        double variance = Arrays.stream(returns)
                .map(value -> Math.pow(value - mean, 2))
                .average()
                .orElse(0.0);

        return new AssetRiskMetrics(varRate, expectedShortfallRate, Math.sqrt(variance));
    }

    public double calculatePortfolioRiskRate(List<Asset> assets, double confidenceLevel, RiskModelType type) {
        return riskModelFactory.create(type, confidenceLevel)
                .calculate(new Portfolio(assets, 1.0));
    }
}
