package com.example.risk.historical.advice;

import org.springframework.stereotype.Component;

@Component
public class DefaultFeedbackPolicy implements FeedbackPolicy {

    @Override
    public String build(String name,
                        String riskLevel,
                        String action,
                        double stopLossGuideRate,
                        double takeProfitGuideRate) {
        return switch (action) {
            case "CUT_LOSS" -> name + " is below the stop-loss guide. Reducing or exiting the position is recommended.";
            case "TAKE_PROFIT" -> name + " exceeded the take-profit guide. Realizing gains has priority.";
            case "PARTIAL_SELL" -> name + " is near the take-profit guide. Partial selling can protect gains.";
            default -> name + " remains in a hold range. Risk=" + riskLevel
                    + ", stop-loss=" + formatPercent(stopLossGuideRate)
                    + ", take-profit=" + formatPercent(takeProfitGuideRate) + ".";
        };
    }

    private String formatPercent(double value) {
        return String.format("%.2f%%", value * 100);
    }
}
