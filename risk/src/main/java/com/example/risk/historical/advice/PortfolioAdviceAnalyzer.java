package com.example.risk.historical.advice;

import com.example.risk.common.exception.CustomException;
import com.example.risk.common.exception.ErrorCode;
import com.example.risk.historical.domain.Asset;
import com.example.risk.historical.domain.RiskModelType;
import com.example.risk.historical.dto.request.PortfolioAdviceRequest;
import com.example.risk.historical.dto.response.PortfolioAdviceResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PortfolioAdviceAnalyzer {

    private final AssetAdvicePolicy assetAdvicePolicy;
    private final RiskStatisticsCalculator riskStatisticsCalculator;
    private final PortfolioOpinionResolver portfolioOpinionResolver;

    public PortfolioAdviceAnalyzer(AssetAdvicePolicy assetAdvicePolicy,
                                   RiskStatisticsCalculator riskStatisticsCalculator,
                                   PortfolioOpinionResolver portfolioOpinionResolver) {
        this.assetAdvicePolicy = assetAdvicePolicy;
        this.riskStatisticsCalculator = riskStatisticsCalculator;
        this.portfolioOpinionResolver = portfolioOpinionResolver;
    }

    public PortfolioAdviceResponse analyze(PortfolioAdviceRequest request) {
        double totalInvestment = request.getAssets().stream()
                .mapToDouble(PortfolioAdviceRequest.AssetAdviceDto::getInvestmentAmount)
                .sum();

        if (totalInvestment <= 0.0) {
            throw new CustomException(ErrorCode.INVALID_INPUT);
        }

        List<PortfolioAdviceResponse.AssetAdvice> assetAdvices = request.getAssets().stream()
                .map(asset -> assetAdvicePolicy.analyze(asset, totalInvestment, request.getConfidenceLevel()))
                .toList();

        List<Asset> portfolioAssets = request.getAssets().stream()
                .map(asset -> new Asset(
                        asset.getName(),
                        asset.getInvestmentAmount() / totalInvestment,
                        asset.getReturns()
                ))
                .toList();

        double portfolioVaRRate = riskStatisticsCalculator.calculatePortfolioRiskRate(
                portfolioAssets,
                request.getConfidenceLevel(),
                RiskModelType.HISTORICAL
        );
        double portfolioExpectedShortfallRate = riskStatisticsCalculator.calculatePortfolioRiskRate(
                portfolioAssets,
                request.getConfidenceLevel(),
                RiskModelType.HISTORICAL_ES
        );
        double currentPortfolioReturnRate = request.getAssets().stream()
                .mapToDouble(asset -> asset.getInvestmentAmount() * asset.getCurrentReturnRate())
                .sum() / totalInvestment;
        double stopLossGuideRate = assetAdvices.stream()
                .mapToDouble(advice -> advice.weight() * advice.stopLossGuideRate())
                .sum();
        double takeProfitGuideRate = assetAdvices.stream()
                .mapToDouble(advice -> advice.weight() * advice.takeProfitGuideRate())
                .sum();

        PortfolioSummaryContext context = new PortfolioSummaryContext(
                assetAdvices,
                currentPortfolioReturnRate,
                stopLossGuideRate,
                takeProfitGuideRate
        );

        return new PortfolioAdviceResponse(
                round(totalInvestment),
                round(currentPortfolioReturnRate),
                round(Math.abs(portfolioVaRRate) * totalInvestment),
                round(Math.abs(portfolioExpectedShortfallRate) * totalInvestment),
                round(stopLossGuideRate),
                round(takeProfitGuideRate),
                portfolioOpinionResolver.resolve(context),
                assetAdvices
        );
    }

    private double round(double value) {
        return Math.round(value * 10000.0) / 10000.0;
    }
}
