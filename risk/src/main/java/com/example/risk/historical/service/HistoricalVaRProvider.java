package com.example.risk.historical.service;

import com.example.risk.historical.domain.HistoricalVaR;
import com.example.risk.historical.domain.RiskModel;
import com.example.risk.historical.domain.RiskModelType;
import org.springframework.stereotype.Component;

@Component
public class HistoricalVaRProvider implements RiskModelProvider {

    @Override
    public RiskModelType getType() {
        return RiskModelType.HISTORICAL;
    }

    @Override
    public RiskModel create(double confidenceLevel) {
        return new HistoricalVaR(confidenceLevel);
    }
}
