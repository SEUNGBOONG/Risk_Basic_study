package com.example.risk.historical.advice;

public interface FeedbackPolicy {

    String build(String name,
                 String riskLevel,
                 String action,
                 double stopLossGuideRate,
                 double takeProfitGuideRate);
}
