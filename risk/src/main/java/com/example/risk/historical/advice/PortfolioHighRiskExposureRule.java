package com.example.risk.historical.advice;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(4)
public class PortfolioHighRiskExposureRule implements PortfolioOpinionRule {

    @Override
    public boolean supports(PortfolioSummaryContext context) {
        long highRiskCount = context.assetAdvices().stream()
                .filter(asset -> "HIGH".equals(asset.riskLevel()))
                .count();
        return highRiskCount >= Math.max(1, context.assetAdvices().size() / 2);
    }

    @Override
    public String message() {
        return "High-risk positions occupy a large share. Hold only with strict stop-loss discipline.";
    }
}
