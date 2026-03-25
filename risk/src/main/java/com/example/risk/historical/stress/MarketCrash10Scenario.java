package com.example.risk.historical.stress;

import com.example.risk.historical.dto.request.StressScenarioType;
import org.springframework.stereotype.Component;

@Component
public class MarketCrash10Scenario implements StressScenario {

    @Override
    public StressScenarioType getType() {
        return StressScenarioType.MARKET_CRASH_10;
    }

    @Override
    public double shockRate(String assetName, String sector) {
        return -0.10;
    }

    @Override
    public String comment() {
        return "시장 전반 10% 하락을 가정한 기본 스트레스 시나리오입니다.";
    }
}
