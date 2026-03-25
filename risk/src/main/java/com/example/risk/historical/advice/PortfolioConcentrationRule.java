package com.example.risk.historical.advice;

import com.example.risk.historical.dto.response.PortfolioAdviceResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(3)
public class PortfolioConcentrationRule implements PortfolioOpinionRule {

    @Override
    public boolean supports(PortfolioSummaryContext context) {
        double maxWeight = context.assetAdvices().stream()
                .mapToDouble(PortfolioAdviceResponse.AssetAdvice::weight)
                .max()
                .orElse(0.0);
        return maxWeight >= 0.4;
    }

    @Override
    public String message() {
        return "One position is too concentrated. Reducing concentration would improve diversification.";
    }
}
