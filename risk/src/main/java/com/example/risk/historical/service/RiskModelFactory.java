package com.example.risk.historical.service;

import com.example.risk.common.exception.CustomException;
import com.example.risk.common.exception.ErrorCode;
import com.example.risk.historical.domain.RiskModel;
import com.example.risk.historical.domain.RiskModelType;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class RiskModelFactory {

    private final Map<RiskModelType, RiskModelProvider> providers;

    public RiskModelFactory(List<RiskModelProvider> providers) {
        this.providers = new EnumMap<>(RiskModelType.class);
        providers.forEach(provider -> this.providers.put(provider.getType(), provider));
    }

    public RiskModel create(RiskModelType type, double confidenceLevel) {
        RiskModelProvider provider = providers.get(type);
        if (provider == null) {
            throw new CustomException(ErrorCode.INVALID_MODEL_TYPE);
        }
        return provider.create(confidenceLevel);
    }
}
