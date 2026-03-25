package com.example.risk.historical.dto.response;

import java.util.List;

public record StressTestResponse(
        double totalInvestment,
        ScenarioResult worstScenario,
        List<ScenarioResult> scenarios
) {

    public record ScenarioResult(
            String scenario,
            double totalLossAmount,
            double totalLossRate,
            String comment,
            List<AssetStressResult> assets
    ) {
    }

    public record AssetStressResult(
            String name,
            String sector,
            double investmentAmount,
            double currentReturnRate,
            double shockedReturnRate,
            double shockedProfitLossAmount,
            double incrementalLossAmount
    ) {
    }
}
