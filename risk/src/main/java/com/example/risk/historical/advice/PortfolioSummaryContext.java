package com.example.risk.historical.advice;

import com.example.risk.historical.dto.response.PortfolioAdviceResponse;

import java.util.List;

public record PortfolioSummaryContext(
        List<PortfolioAdviceResponse.AssetAdvice> assetAdvices,
        double currentPortfolioReturnRate,
        double stopLossGuideRate,
        double takeProfitGuideRate
) {
}
