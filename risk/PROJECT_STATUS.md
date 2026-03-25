# Risk Project Status

## 1. Current Goal

This project is building a financial risk management backend that can:

- calculate historical VaR and Expected Shortfall
- analyze a portfolio with 1 to 5 assets
- run stress tests under extreme scenarios
- return per-asset guidance such as hold, take-profit, partial-sell, and stop-loss
- summarize portfolio-level risk

## 2. Implemented So Far

### 2.1 Historical Risk Calculation

Implemented:

- `POST /api/historical/var`
- historical VaR calculation
- historical Expected Shortfall calculation

Related files:

- `src/main/java/com/example/risk/historical/controller/HistoricalVaRController.java`
- `src/main/java/com/example/risk/historical/domain/HistoricalVaR.java`
- `src/main/java/com/example/risk/historical/domain/HistoricalES.java`
- `src/main/java/com/example/risk/historical/service/RiskService.java`

### 2.2 Portfolio Advice API

Implemented:

- `POST /api/historical/advice`
- input of up to 5 assets
- asset name, investment amount, current return rate, and historical returns input
- portfolio summary response
- per-asset feedback response

Request DTO:

- `PortfolioAdviceRequest`

Response DTO:

- `PortfolioAdviceResponse`

Per-asset response includes:

- weight
- investment amount
- current return rate
- current profit/loss amount
- VaR rate
- Expected Shortfall rate
- stop-loss guide rate
- take-profit guide rate
- risk level
- action
- feedback

Related files:

- `src/main/java/com/example/risk/historical/dto/request/PortfolioAdviceRequest.java`
- `src/main/java/com/example/risk/historical/dto/response/PortfolioAdviceResponse.java`

### 2.3 Stress Test API

Implemented:

- `POST /api/historical/stress-test`
- multiple stress scenarios in one request
- per-asset shocked return and shocked PnL calculation
- scenario-level total loss aggregation
- worst scenario selection

Current preset scenarios:

- `MARKET_CRASH_10`
- `MARKET_CRASH_20`
- `SEMICONDUCTOR_SHOCK`
- `LIQUIDITY_FREEZE`

Related files:

- `src/main/java/com/example/risk/historical/dto/request/StressTestRequest.java`
- `src/main/java/com/example/risk/historical/dto/response/StressTestResponse.java`
- `src/main/java/com/example/risk/historical/stress/StressTestAnalyzer.java`
- `src/main/java/com/example/risk/historical/stress/StressScenarioFactory.java`

### 2.4 Advice Decision Rules

Implemented default rule set for:

- stop-loss guide calculation
- take-profit guide calculation
- risk level classification
- action classification
- feedback generation
- portfolio opinion generation

Current action outputs:

- `CUT_LOSS`
- `TAKE_PROFIT`
- `PARTIAL_SELL`
- `HOLD`

### 2.5 OCP and Object-Oriented Refactoring

Refactoring was applied so the code is more extensible.

Applied principles:

- separated risk model creation from service logic
- separated advice calculation from orchestration
- separated each decision rule into policy interfaces
- separated portfolio opinion into ordered rule objects
- separated stress scenarios into scenario strategy objects

This means new logic can be added with less modification of existing classes.

Examples:

- new risk model can be added through `RiskModelProvider`
- new stop-loss or take-profit logic can be added by replacing policy implementations
- new portfolio opinion logic can be added by creating another `PortfolioOpinionRule`
- new stress scenario can be added by implementing `StressScenario`

Key files:

- `src/main/java/com/example/risk/historical/service/RiskModelProvider.java`
- `src/main/java/com/example/risk/historical/service/RiskModelFactory.java`
- `src/main/java/com/example/risk/historical/advice/DefaultAssetAdvicePolicy.java`
- `src/main/java/com/example/risk/historical/advice/PortfolioAdviceAnalyzer.java`
- `src/main/java/com/example/risk/historical/advice/PortfolioOpinionResolver.java`
- `src/main/java/com/example/risk/historical/stress/StressScenario.java`
- `src/main/java/com/example/risk/historical/stress/StressTestAnalyzer.java`

## 3. Tests Added

Implemented tests for:

- portfolio advice summary calculation
- stop-loss floor behavior
- stress test worst scenario selection

Test file:

- `src/test/java/com/example/risk/historical/service/RiskServiceTest.java`

Last checked state:

- `./gradlew test` passed

## 4. What Is Still Missing

### 4.1 User-Specific Risk Preference

Not implemented yet.

Examples:

- conservative
- neutral
- aggressive

This should affect:

- stop-loss guide
- take-profit guide
- action threshold
- stress-test interpretation wording

### 4.2 Korean Feedback Text Cleanup

Some advice-related text is still in English.

For product quality, this should be unified into Korean if the target users are Korean-speaking.

### 4.3 Real Market Data Integration

Not implemented yet.

Currently the API expects historical return arrays or explicit stress test inputs from the user.

Later improvements may include:

- stock code input
- market data fetch
- automatic return series generation

### 4.4 Custom Stress Scenario Input

Currently only preset scenarios are supported.

Later improvements may include:

- user-defined shock percent
- sector-specific custom shocks
- ticker-specific crash assumptions

## 5. Recommended Next Step

The highest priority next feature is:

1. add user-specific risk profiles such as conservative, neutral, and aggressive
2. support custom stress scenarios in addition to presets
3. connect real market data or ticker-based return generation

## 6. Summary

Implemented:

- historical VaR and ES calculation
- portfolio advice API
- stress test API
- per-asset recommendation output
- OCP-oriented refactoring
- test coverage for core advice behavior and stress test behavior

Not yet implemented:

- user risk profile support
- real market data integration
- Korean feedback unification
- custom stress scenario support
