package com.example.risk.historical.advice;

public interface ActionPolicy {

    String determine(double currentReturnRate, double stopLossGuideRate, double takeProfitGuideRate);
}
