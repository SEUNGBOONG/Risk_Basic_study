package com.example.risk.historical.stress;

import com.example.risk.common.exception.CustomException;
import com.example.risk.common.exception.ErrorCode;
import com.example.risk.historical.dto.request.StressScenarioType;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class StressScenarioFactory {

    private final Map<StressScenarioType, StressScenario> scenarios;

    public StressScenarioFactory(List<StressScenario> scenarios) {
        this.scenarios = new EnumMap<>(StressScenarioType.class);
        scenarios.forEach(scenario -> this.scenarios.put(scenario.getType(), scenario));
    }

    public StressScenario get(StressScenarioType type) {
        StressScenario scenario = scenarios.get(type);
        if (scenario == null) {
            throw new CustomException(ErrorCode.INVALID_INPUT);
        }
        return scenario;
    }
}
