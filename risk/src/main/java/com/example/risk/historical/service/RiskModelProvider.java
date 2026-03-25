package com.example.risk.historical.service;

import com.example.risk.historical.domain.RiskModel;
import com.example.risk.historical.domain.RiskModelType;

public interface RiskModelProvider {

    RiskModelType getType();

    RiskModel create(double confidenceLevel);
}
