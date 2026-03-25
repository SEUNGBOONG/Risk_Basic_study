package com.example.risk.historical.domain;

import java.util.Arrays;

public class HistoricalES implements RiskModel{

    private final double confidenceLevel;

    public HistoricalES(double confidenceLevel) {
        this.confidenceLevel = confidenceLevel;
    }

    @Override
    public double calculate(Portfolio portfolio) {

        double[] returns = portfolio.calculatePortfolioReturns();

        Arrays.sort(returns);

        int cutoff = (int) ((1 - confidenceLevel) * returns.length);

        double sum = 0.0;

        for (int i = 0; i <= cutoff; i++) {
            sum += returns[i];
        }

        return sum / (cutoff + 1);
    }
}
