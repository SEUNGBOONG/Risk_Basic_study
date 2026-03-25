package com.example.risk.historical.domain;

import lombok.Getter;

@Getter
public class Asset {

    private final String name;
    private final double weight;
    private final double[] returns;

    public Asset(String name, double weight, double[] returns) {
        this.name = name;
        this.weight = weight;
        this.returns = returns;
    }

}