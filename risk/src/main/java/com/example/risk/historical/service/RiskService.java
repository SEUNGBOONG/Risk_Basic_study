package com.example.risk.historical.service;

import com.example.risk.historical.advice.PortfolioAdviceAnalyzer;
import com.example.risk.historical.domain.Asset;
import com.example.risk.historical.domain.Portfolio;
import com.example.risk.historical.domain.RiskModel;
import com.example.risk.historical.domain.RiskModelType;
import com.example.risk.historical.dto.request.PortfolioAdviceRequest;
import com.example.risk.historical.dto.request.StressTestRequest;
import com.example.risk.historical.dto.response.PortfolioAdviceResponse;
import com.example.risk.historical.dto.response.StressTestResponse;
import com.example.risk.historical.stress.StressTestAnalyzer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RiskService {

    private final RiskModelFactory riskModelFactory;
    private final PortfolioAdviceAnalyzer portfolioAdviceAnalyzer;
    private final StressTestAnalyzer stressTestAnalyzer;

    public RiskService(RiskModelFactory riskModelFactory,
                       PortfolioAdviceAnalyzer portfolioAdviceAnalyzer,
                       StressTestAnalyzer stressTestAnalyzer) {
        this.riskModelFactory = riskModelFactory;
        this.portfolioAdviceAnalyzer = portfolioAdviceAnalyzer;
        this.stressTestAnalyzer = stressTestAnalyzer;
    }

    public double calculateVaRAmount(List<Asset> assets,
                                     double confidenceLevel,
                                     RiskModelType type,
                                     double totalValue) {

        Portfolio portfolio = new Portfolio(assets, totalValue);
        RiskModel model = riskModelFactory.create(type, confidenceLevel);
        double riskRate = model.calculate(portfolio);

        return Math.abs(riskRate) * totalValue;
    }

    public PortfolioAdviceResponse analyzePortfolio(PortfolioAdviceRequest request) {
        return portfolioAdviceAnalyzer.analyze(request);
    }

    public StressTestResponse analyzeStressTest(StressTestRequest request) {
        return stressTestAnalyzer.analyze(request);
    }
}
