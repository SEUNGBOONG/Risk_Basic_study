package com.example.risk.historical.advice;

public interface PortfolioOpinionRule {

    boolean supports(PortfolioSummaryContext context);

    String message();
}
