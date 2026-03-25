package com.example.risk.historical.dto.response;

import java.util.List;

public record PortfolioAdviceResponse(
        double totalInvestment,
        double currentPortfolioReturnRate,
        double portfolioVaRAmount,
        double portfolioExpectedShortfallAmount,
        double stopLossGuideRate,
        double takeProfitGuideRate,
        String portfolioOpinion,
        List<AssetAdvice> assets
) {

    public record AssetAdvice(
            String name,
            double weight,
            double investmentAmount,
            double currentReturnRate,
            double currentProfitLossAmount,
            double varRate,
            double expectedShortfallRate,
            double stopLossGuideRate,
            double takeProfitGuideRate,
            String riskLevel,
            String action,
            String feedback
    ) {
    }
}
