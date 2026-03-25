package com.example.risk.historical.advice;

import org.springframework.stereotype.Component;

@Component
public class DefaultActionPolicy implements ActionPolicy {

    @Override
    public String determine(double currentReturnRate, double stopLossGuideRate, double takeProfitGuideRate) {
        if (currentReturnRate <= stopLossGuideRate) {
            return "CUT_LOSS";
        }
        if (currentReturnRate >= takeProfitGuideRate) {
            return "TAKE_PROFIT";
        }
        if (currentReturnRate >= takeProfitGuideRate * 0.7) {
            return "PARTIAL_SELL";
        }
        return "HOLD";
    }
}
