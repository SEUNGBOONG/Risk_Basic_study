package com.example.risk.historical.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;

import java.util.List;

@Getter
public class StressTestRequest {

    @NotNull
    @Size(min = 1, max = 5)
    @Valid
    private List<StressAssetDto> assets;

    @NotNull
    @Size(min = 1)
    private List<StressScenarioType> scenarios;

    @Getter
    public static class StressAssetDto {
        @NotBlank
        private String name;

        @NotBlank
        private String sector;

        @NotNull
        @DecimalMin("0.0")
        private Double investmentAmount;

        @NotNull
        @DecimalMin("-1.0")
        @DecimalMax("10.0")
        private Double currentReturnRate;
    }
}
