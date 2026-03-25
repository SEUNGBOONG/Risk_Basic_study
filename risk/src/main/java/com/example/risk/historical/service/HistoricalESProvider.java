package com.example.risk.historical.service;

import com.example.risk.historical.domain.HistoricalES;
import com.example.risk.historical.domain.RiskModel;
import com.example.risk.historical.domain.RiskModelType;
import org.springframework.stereotype.Component;

@Component
public class HistoricalESProvider implements RiskModelProvider {

    @Override
    public RiskModelType getType() {
        return RiskModelType.HISTORICAL_ES;
    }

    @Override
    public RiskModel create(double confidenceLevel) {
        return new HistoricalES(confidenceLevel);
    }
}
