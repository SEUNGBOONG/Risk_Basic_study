package com.example.risk.historical.stress;

import com.example.risk.historical.dto.request.StressScenarioType;
import org.springframework.stereotype.Component;

@Component
public class LiquidityFreezeScenario implements StressScenario {

    @Override
    public StressScenarioType getType() {
        return StressScenarioType.LIQUIDITY_FREEZE;
    }

    @Override
    public double shockRate(String assetName, String sector) {
        if ("semiconductor".equalsIgnoreCase(sector) || "반도체".equals(sector)) {
            return -0.18;
        }
        if ("finance".equalsIgnoreCase(sector) || "금융".equals(sector)) {
            return -0.15;
        }
        return -0.12;
    }

    @Override
    public String comment() {
        return "유동성 경색으로 대부분 자산이 동반 하락하는 시나리오입니다.";
    }
}
