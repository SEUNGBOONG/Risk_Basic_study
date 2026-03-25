package com.example.risk.historical.advice;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
public class PortfolioLossRule implements PortfolioOpinionRule {

    @Override
    public boolean supports(PortfolioSummaryContext context) {
        return context.currentPortfolioReturnRate() <= context.stopLossGuideRate();
    }

    @Override
    public String message() {
        return "Portfolio loss reached the stop-loss guide. Defensive rebalancing is recommended.";
    }
}
