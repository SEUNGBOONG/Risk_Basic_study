package com.example.risk.historical.advice;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PortfolioOpinionResolver {

    private final List<PortfolioOpinionRule> rules;

    public PortfolioOpinionResolver(List<PortfolioOpinionRule> rules) {
        this.rules = rules;
    }

    public String resolve(PortfolioSummaryContext context) {
        return rules.stream()
                .filter(rule -> rule.supports(context))
                .findFirst()
                .map(PortfolioOpinionRule::message)
                .orElse("No portfolio opinion available.");
    }
}
