package com.example.risk.historical.domain;

import java.util.Arrays;

public class HistoricalVaR implements RiskModel {

    private final double confidenceLevel;

    public HistoricalVaR(double confidenceLevel) {
        this.confidenceLevel = confidenceLevel;
    }

    @Override
    public double calculate(Portfolio portfolio) {

        double[] returns = portfolio.calculatePortfolioReturns();

        Arrays.sort(returns);

        int index = (int) ((1 - confidenceLevel) * returns.length);

        return returns[index];
    }
}