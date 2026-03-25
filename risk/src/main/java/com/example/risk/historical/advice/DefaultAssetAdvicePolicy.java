package com.example.risk.historical.advice;

import com.example.risk.historical.dto.request.PortfolioAdviceRequest;
import com.example.risk.historical.dto.response.PortfolioAdviceResponse;
import org.springframework.stereotype.Component;

@Component
public class DefaultAssetAdvicePolicy implements AssetAdvicePolicy {

    private final RiskStatisticsCalculator riskStatisticsCalculator;
    private final StopLossGuidePolicy stopLossGuidePolicy;
    private final TakeProfitGuidePolicy takeProfitGuidePolicy;
    private final RiskLevelPolicy riskLevelPolicy;
    private final ActionPolicy actionPolicy;
    private final FeedbackPolicy feedbackPolicy;

    public DefaultAssetAdvicePolicy(RiskStatisticsCalculator riskStatisticsCalculator,
                                    StopLossGuidePolicy stopLossGuidePolicy,
                                    TakeProfitGuidePolicy takeProfitGuidePolicy,
                                    RiskLevelPolicy riskLevelPolicy,
                                    ActionPolicy actionPolicy,
                                    FeedbackPolicy feedbackPolicy) {
        this.riskStatisticsCalculator = riskStatisticsCalculator;
        this.stopLossGuidePolicy = stopLossGuidePolicy;
        this.takeProfitGuidePolicy = takeProfitGuidePolicy;
        this.riskLevelPolicy = riskLevelPolicy;
        this.actionPolicy = actionPolicy;
        this.feedbackPolicy = feedbackPolicy;
    }

    @Override
    public PortfolioAdviceResponse.AssetAdvice analyze(PortfolioAdviceRequest.AssetAdviceDto asset,
                                                       double totalInvestment,
                                                       double confidenceLevel) {
        double weight = asset.getInvestmentAmount() / totalInvestment;
        AssetRiskMetrics metrics = riskStatisticsCalculator.calculateAssetMetrics(asset.getReturns(), confidenceLevel);
        double stopLossGuideRate = stopLossGuidePolicy.calculate(metrics);
        double takeProfitGuideRate = takeProfitGuidePolicy.calculate(metrics);
        String riskLevel = riskLevelPolicy.classify(metrics);
        String action = actionPolicy.determine(asset.getCurrentReturnRate(), stopLossGuideRate, takeProfitGuideRate);

        return new PortfolioAdviceResponse.AssetAdvice(
                asset.getName(),
                round(weight),
                round(asset.getInvestmentAmount()),
                round(asset.getCurrentReturnRate()),
                round(asset.getInvestmentAmount() * asset.getCurrentReturnRate()),
                round(metrics.varRate()),
                round(metrics.expectedShortfallRate()),
                round(stopLossGuideRate),
                round(takeProfitGuideRate),
                riskLevel,
                action,
                feedbackPolicy.build(asset.getName(), riskLevel, action, stopLossGuideRate, takeProfitGuideRate)
        );
    }

    private double round(double value) {
        return Math.round(value * 10000.0) / 10000.0;
    }
}
