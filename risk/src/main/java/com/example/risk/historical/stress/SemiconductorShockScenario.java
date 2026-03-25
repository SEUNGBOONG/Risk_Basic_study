package com.example.risk.historical.stress;

import com.example.risk.historical.dto.request.StressScenarioType;
import org.springframework.stereotype.Component;

@Component
public class SemiconductorShockScenario implements StressScenario {

    @Override
    public StressScenarioType getType() {
        return StressScenarioType.SEMICONDUCTOR_SHOCK;
    }

    @Override
    public double shockRate(String assetName, String sector) {
        if ("semiconductor".equalsIgnoreCase(sector) || "반도체".equals(sector)) {
            return -0.25;
        }
        return -0.08;
    }

    @Override
    public String comment() {
        return "반도체 섹터 급락과 연쇄 약세를 가정한 시나리오입니다.";
    }
}
