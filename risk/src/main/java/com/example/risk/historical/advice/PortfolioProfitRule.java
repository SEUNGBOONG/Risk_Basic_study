package com.example.risk.historical.advice;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class PortfolioProfitRule implements PortfolioOpinionRule {

    @Override
    public boolean supports(PortfolioSummaryContext context) {
        return context.currentPortfolioReturnRate() >= context.takeProfitGuideRate();
    }

    @Override
    public String message() {
        return "Portfolio gain exceeded the take-profit guide. Locking in gains should be considered.";
    }
}
