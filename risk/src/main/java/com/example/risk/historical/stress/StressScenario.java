package com.example.risk.historical.stress;

import com.example.risk.historical.dto.request.StressScenarioType;

public interface StressScenario {

    StressScenarioType getType();

    double shockRate(String assetName, String sector);

    String comment();
}
