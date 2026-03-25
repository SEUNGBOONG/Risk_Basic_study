package com.example.risk.historical.advice;

import com.example.risk.historical.dto.request.PortfolioAdviceRequest;
import com.example.risk.historical.dto.response.PortfolioAdviceResponse;

public interface AssetAdvicePolicy {

    PortfolioAdviceResponse.AssetAdvice analyze(PortfolioAdviceRequest.AssetAdviceDto asset,
                                                double totalInvestment,
                                                double confidenceLevel);
}
