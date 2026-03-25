package com.example.risk.historical.service;

import com.example.risk.historical.advice.DefaultActionPolicy;
import com.example.risk.historical.advice.DefaultAssetAdvicePolicy;
import com.example.risk.historical.advice.DefaultFeedbackPolicy;
import com.example.risk.historical.advice.DefaultRiskLevelPolicy;
import com.example.risk.historical.advice.DefaultStopLossGuidePolicy;
import com.example.risk.historical.advice.DefaultTakeProfitGuidePolicy;
import com.example.risk.historical.advice.PortfolioAdviceAnalyzer;
import com.example.risk.historical.advice.PortfolioConcentrationRule;
import com.example.risk.historical.advice.PortfolioHighRiskExposureRule;
import com.example.risk.historical.advice.PortfolioLossRule;
import com.example.risk.historical.advice.PortfolioOpinionResolver;
import com.example.risk.historical.advice.PortfolioProfitRule;
import com.example.risk.historical.advice.PortfolioStableRule;
import com.example.risk.historical.advice.RiskStatisticsCalculator;
import com.example.risk.historical.dto.request.PortfolioAdviceRequest;
import com.example.risk.historical.dto.request.StressScenarioType;
import com.example.risk.historical.dto.request.StressTestRequest;
import com.example.risk.historical.dto.response.PortfolioAdviceResponse;
import com.example.risk.historical.dto.response.StressTestResponse;
import com.example.risk.historical.stress.LiquidityFreezeScenario;
import com.example.risk.historical.stress.MarketCrash10Scenario;
import com.example.risk.historical.stress.MarketCrash20Scenario;
import com.example.risk.historical.stress.SemiconductorShockScenario;
import com.example.risk.historical.stress.StressScenarioFactory;
import com.example.risk.historical.stress.StressTestAnalyzer;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RiskServiceTest {

    private final RiskService riskService = createRiskService();

    @Test
    void analyzePortfolioReturnsAssetAdviceAndPortfolioSummary() {
        PortfolioAdviceRequest request = new PortfolioAdviceRequest();
        ReflectionTestUtils.setField(request, "confidenceLevel", 0.95);
        ReflectionTestUtils.setField(request, "assets", List.of(
                asset("SamsungElectronics", 1_000_000.0, 0.12, stableReturns()),
                asset("SKHynix", 500_000.0, -0.08, volatileReturns())
        ));

        PortfolioAdviceResponse response = riskService.analyzePortfolio(request);

        assertEquals(1_500_000.0, response.totalInvestment());
        assertEquals(2, response.assets().size());
        assertTrue(response.portfolioVaRAmount() > 0.0);
        assertTrue(response.portfolioExpectedShortfallAmount() >= response.portfolioVaRAmount());

        PortfolioAdviceResponse.AssetAdvice samsung = response.assets().get(0);
        PortfolioAdviceResponse.AssetAdvice hynix = response.assets().get(1);

        assertEquals("TAKE_PROFIT", samsung.action());
        assertEquals("HOLD", hynix.action());
        assertTrue(samsung.takeProfitGuideRate() > 0.0);
        assertTrue(hynix.stopLossGuideRate() < 0.0);
    }

    @Test
    void stopLossGuideRateStaysWithinConfiguredFloor() {
        PortfolioAdviceRequest request = new PortfolioAdviceRequest();
        ReflectionTestUtils.setField(request, "confidenceLevel", 0.95);
        ReflectionTestUtils.setField(request, "assets", List.of(
                asset("HighBeta", 1_000_000.0, -0.02, extremeLossReturns())
        ));

        PortfolioAdviceResponse response = riskService.analyzePortfolio(request);

        assertEquals(-0.15, response.assets().get(0).stopLossGuideRate());
    }

    @Test
    void analyzeStressTestReturnsWorstScenario() {
        StressTestRequest request = new StressTestRequest();
        ReflectionTestUtils.setField(request, "assets", List.of(
                stressAsset("SamsungElectronics", "semiconductor", 1_000_000.0, 0.10),
                stressAsset("KBFinancial", "finance", 500_000.0, 0.03)
        ));
        ReflectionTestUtils.setField(request, "scenarios", List.of(
                StressScenarioType.MARKET_CRASH_10,
                StressScenarioType.SEMICONDUCTOR_SHOCK,
                StressScenarioType.LIQUIDITY_FREEZE
        ));

        StressTestResponse response = riskService.analyzeStressTest(request);

        assertEquals(1_500_000.0, response.totalInvestment());
        assertEquals("SEMICONDUCTOR_SHOCK", response.worstScenario().scenario());
        assertEquals(3, response.scenarios().size());
        assertTrue(response.worstScenario().totalLossAmount() >= response.scenarios().get(0).totalLossAmount());
    }

    private PortfolioAdviceRequest.AssetAdviceDto asset(String name,
                                                        double investmentAmount,
                                                        double currentReturnRate,
                                                        double[] returns) {
        PortfolioAdviceRequest.AssetAdviceDto asset = new PortfolioAdviceRequest.AssetAdviceDto();
        ReflectionTestUtils.setField(asset, "name", name);
        ReflectionTestUtils.setField(asset, "investmentAmount", investmentAmount);
        ReflectionTestUtils.setField(asset, "currentReturnRate", currentReturnRate);
        ReflectionTestUtils.setField(asset, "returns", returns);
        return asset;
    }

    private double[] stableReturns() {
        return new double[]{
                -0.012, -0.009, -0.008, -0.006, -0.004,
                -0.003, -0.002, 0.001, 0.003, 0.004,
                0.005, 0.006, 0.008, 0.009, 0.011,
                0.012, 0.013, 0.015, 0.016, 0.018
        };
    }

    private double[] volatileReturns() {
        return new double[]{
                -0.11, -0.09, -0.08, -0.07, -0.06,
                -0.04, -0.03, -0.02, 0.01, 0.02,
                0.03, 0.04, 0.05, 0.06, 0.08,
                0.09, 0.1, 0.11, 0.12, 0.14
        };
    }

    private double[] extremeLossReturns() {
        return new double[]{
                -0.35, -0.3, -0.28, -0.25, -0.2,
                -0.18, -0.15, -0.12, -0.1, -0.08,
                -0.05, -0.03, -0.02, -0.01, 0.0,
                0.01, 0.02, 0.03, 0.04, 0.05
        };
    }

    private StressTestRequest.StressAssetDto stressAsset(String name,
                                                         String sector,
                                                         double investmentAmount,
                                                         double currentReturnRate) {
        StressTestRequest.StressAssetDto asset = new StressTestRequest.StressAssetDto();
        ReflectionTestUtils.setField(asset, "name", name);
        ReflectionTestUtils.setField(asset, "sector", sector);
        ReflectionTestUtils.setField(asset, "investmentAmount", investmentAmount);
        ReflectionTestUtils.setField(asset, "currentReturnRate", currentReturnRate);
        return asset;
    }

    private RiskService createRiskService() {
        RiskModelFactory riskModelFactory = new RiskModelFactory(List.of(
                new HistoricalVaRProvider(),
                new HistoricalESProvider()
        ));
        RiskStatisticsCalculator riskStatisticsCalculator = new RiskStatisticsCalculator(riskModelFactory);
        DefaultAssetAdvicePolicy assetAdvicePolicy = new DefaultAssetAdvicePolicy(
                riskStatisticsCalculator,
                new DefaultStopLossGuidePolicy(),
                new DefaultTakeProfitGuidePolicy(),
                new DefaultRiskLevelPolicy(),
                new DefaultActionPolicy(),
                new DefaultFeedbackPolicy()
        );
        PortfolioOpinionResolver portfolioOpinionResolver = new PortfolioOpinionResolver(List.of(
                new PortfolioLossRule(),
                new PortfolioProfitRule(),
                new PortfolioConcentrationRule(),
                new PortfolioHighRiskExposureRule(),
                new PortfolioStableRule()
        ));
        PortfolioAdviceAnalyzer portfolioAdviceAnalyzer = new PortfolioAdviceAnalyzer(
                assetAdvicePolicy,
                riskStatisticsCalculator,
                portfolioOpinionResolver
        );
        StressScenarioFactory stressScenarioFactory = new StressScenarioFactory(List.of(
                new MarketCrash10Scenario(),
                new MarketCrash20Scenario(),
                new SemiconductorShockScenario(),
                new LiquidityFreezeScenario()
        ));
        StressTestAnalyzer stressTestAnalyzer = new StressTestAnalyzer(stressScenarioFactory);
        return new RiskService(riskModelFactory, portfolioAdviceAnalyzer, stressTestAnalyzer);
    }
}
