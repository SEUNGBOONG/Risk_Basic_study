package com.example.risk.historical.stress;

import com.example.risk.common.exception.CustomException;
import com.example.risk.common.exception.ErrorCode;
import com.example.risk.historical.dto.request.StressTestRequest;
import com.example.risk.historical.dto.response.StressTestResponse;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component
public class StressTestAnalyzer {

    private final StressScenarioFactory stressScenarioFactory;

    public StressTestAnalyzer(StressScenarioFactory stressScenarioFactory) {
        this.stressScenarioFactory = stressScenarioFactory;
    }

    public StressTestResponse analyze(StressTestRequest request) {
        double totalInvestment = request.getAssets().stream()
                .mapToDouble(StressTestRequest.StressAssetDto::getInvestmentAmount)
                .sum();

        if (totalInvestment <= 0.0) {
            throw new CustomException(ErrorCode.INVALID_INPUT);
        }

        List<StressTestResponse.ScenarioResult> scenarioResults = request.getScenarios().stream()
                .distinct()
                .map(type -> analyzeScenario(type, request))
                .toList();

        StressTestResponse.ScenarioResult worstScenario = scenarioResults.stream()
                .max(Comparator.comparingDouble(StressTestResponse.ScenarioResult::totalLossAmount))
                .orElseThrow(() -> new CustomException(ErrorCode.INVALID_INPUT));

        return new StressTestResponse(
                round(totalInvestment),
                worstScenario,
                scenarioResults
        );
    }

    private StressTestResponse.ScenarioResult analyzeScenario(com.example.risk.historical.dto.request.StressScenarioType type,
                                                              StressTestRequest request) {
        StressScenario scenario = stressScenarioFactory.get(type);
        double totalInvestment = request.getAssets().stream()
                .mapToDouble(StressTestRequest.StressAssetDto::getInvestmentAmount)
                .sum();

        List<StressTestResponse.AssetStressResult> assetResults = request.getAssets().stream()
                .map(asset -> analyzeAsset(asset, scenario))
                .toList();

        double totalLossAmount = assetResults.stream()
                .mapToDouble(StressTestResponse.AssetStressResult::incrementalLossAmount)
                .sum();

        return new StressTestResponse.ScenarioResult(
                type.name(),
                round(totalLossAmount),
                round(totalLossAmount / totalInvestment),
                scenario.comment(),
                assetResults
        );
    }

    private StressTestResponse.AssetStressResult analyzeAsset(StressTestRequest.StressAssetDto asset,
                                                              StressScenario scenario) {
        double shockRate = scenario.shockRate(asset.getName(), asset.getSector());
        double shockedReturnRate = asset.getCurrentReturnRate() + shockRate;
        double currentProfitLossAmount = asset.getInvestmentAmount() * asset.getCurrentReturnRate();
        double shockedProfitLossAmount = asset.getInvestmentAmount() * shockedReturnRate;
        double incrementalLossAmount = Math.max(currentProfitLossAmount - shockedProfitLossAmount, 0.0);

        return new StressTestResponse.AssetStressResult(
                asset.getName(),
                asset.getSector(),
                round(asset.getInvestmentAmount()),
                round(asset.getCurrentReturnRate()),
                round(shockedReturnRate),
                round(shockedProfitLossAmount),
                round(incrementalLossAmount)
        );
    }

    private double round(double value) {
        return Math.round(value * 10000.0) / 10000.0;
    }
}
