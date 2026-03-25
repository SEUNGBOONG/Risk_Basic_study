package com.example.risk.historical.stress;

import com.example.risk.historical.dto.request.StressScenarioType;
import org.springframework.stereotype.Component;

@Component
public class MarketCrash20Scenario implements StressScenario {

    @Override
    public StressScenarioType getType() {
        return StressScenarioType.MARKET_CRASH_20;
    }

    @Override
    public double shockRate(String assetName, String sector) {
        return -0.20;
    }

    @Override
    public String comment() {
        return "시장 급락 20% 상황을 가정한 보수적 스트레스 시나리오입니다.";
    }
}
