package com.example.risk.historical.dto.request;

import com.example.risk.historical.domain.Asset;
import com.example.risk.historical.domain.RiskModelType;
import jakarta.validation.constraints.*;
import lombok.Getter;

import java.util.List;

@Getter
public class VaRRequest {

    // getter
    @NotNull
    private List<AssetDto> assets;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("1.0")
    private Double confidenceLevel;

    @NotNull
    private RiskModelType modelType;

    @NotNull
    @DecimalMin("0.0")
    private Double totalValue;

    public static class AssetDto {
        public String name;
        public double weight;
        public double[] returns;
    }

    public List<Asset> toAssets() {
        return assets.stream()
                .map(a -> new Asset(a.name, a.weight, a.returns))
                .toList();
    }

}