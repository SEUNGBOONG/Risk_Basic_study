package com.example.risk.historical.controller;

import com.example.risk.common.response.ApiResponse;
import com.example.risk.historical.dto.request.PortfolioAdviceRequest;
import com.example.risk.historical.dto.request.StressTestRequest;
import com.example.risk.historical.dto.request.VaRRequest;
import com.example.risk.historical.dto.response.PortfolioAdviceResponse;
import com.example.risk.historical.dto.response.StressTestResponse;
import com.example.risk.historical.dto.response.VaRResponse;
import com.example.risk.historical.service.RiskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/historical")
public class HistoricalVaRController {

    private final RiskService service;

    public HistoricalVaRController(RiskService service) {
        this.service = service;
    }

    @PostMapping("/var")
    public ApiResponse<VaRResponse> calculate(@Valid @RequestBody VaRRequest request) {

        double varAmount = service.calculateVaRAmount(
                request.toAssets(),
                request.getConfidenceLevel(),
                request.getModelType(),
                request.getTotalValue()
        );

        return ApiResponse.success(new VaRResponse(varAmount));
    }

    @PostMapping("/advice")
    public ApiResponse<PortfolioAdviceResponse> analyzePortfolio(@Valid @RequestBody PortfolioAdviceRequest request) {
        return ApiResponse.success(service.analyzePortfolio(request));
    }

    @PostMapping("/stress-test")
    public ApiResponse<StressTestResponse> stressTest(@Valid @RequestBody StressTestRequest request) {
        return ApiResponse.success(service.analyzeStressTest(request));
    }
}
