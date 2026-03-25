package com.example.risk.historical.domain;

import java.util.List;

public class Portfolio {

    private final List<Asset> assets;
    private final double totalValue;

    public Portfolio(List<Asset> assets, double totalValue) {
        this.assets = assets;
        this.totalValue = totalValue;
    }

    public double[] calculatePortfolioReturns() {

        int length = assets.get(0).getReturns().length;
        double[] portfolioReturns = new double[length];

        for (int i = 0; i < length; i++) {
            double dailyReturn = 0.0;

            for (Asset asset : assets) {
                dailyReturn += asset.getWeight() * asset.getReturns()[i];
            }

            portfolioReturns[i] = dailyReturn;
        }

        return portfolioReturns;
    }
}