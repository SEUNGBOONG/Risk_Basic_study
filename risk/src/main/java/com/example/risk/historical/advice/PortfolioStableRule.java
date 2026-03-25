package com.example.risk.historical.advice;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(5)
public class PortfolioStableRule implements PortfolioOpinionRule {

    @Override
    public boolean supports(PortfolioSummaryContext context) {
        return true;
    }

    @Override
    public String message() {
        return "The portfolio is within a hold range. Manage it with each asset's stop-loss and take-profit guide.";
    }
}
