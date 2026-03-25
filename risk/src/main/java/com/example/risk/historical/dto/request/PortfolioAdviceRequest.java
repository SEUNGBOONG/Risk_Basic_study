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
public class PortfolioAdviceRequest {

    @NotNull
    @Size(min = 1, max = 5)
    @Valid
    private List<AssetAdviceDto> assets;

    @NotNull
    @DecimalMin("0.80")
    @DecimalMax("0.99")
    private Double confidenceLevel;

    @Getter
    public static class AssetAdviceDto {
        @NotBlank
        private String name;

        @NotNull
        @DecimalMin("0.0")
        private Double investmentAmount;

        @NotNull
        @DecimalMin("-1.0")
        @DecimalMax("10.0")
        private Double currentReturnRate;

        @NotNull
        @Size(min = 20)
        private double[] returns;
    }
}
