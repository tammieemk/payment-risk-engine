# Payment Risk Engine

A modular payment risk engine built in Java using the **Strategy Pattern** to evaluate transactions against pluggable fraud rules.

## Architecture

```mermaid
flowchart LR
    T[Transaction] --> E[RiskEngine]
    R1[HighAmountRule] -.-> I((RiskRule))
    R2[HighMerchantRule] -.-> I
    I --> E
    E --> Res[RiskResult]
```

- **Data Models:**
  - `Merchant` — stores merchant details, daily limit, and `RiskTier` (`LOW`, `MEDIUM`, `HIGH`)
  - `Transaction` — stores transaction ID, associated `Merchant`, timestamp, amount, and `TransacType` (`DEBIT`, `CREDIT`, `REFUND`)
- **Risk Rules (`RiskRule` interface):**
  - `HighAmountRule` — flags transactions that exceed a configurable dollar threshold
  - `HighMerchantRule` — flags `REFUND` transactions coming from `HIGH`-risk merchants
- **Engine & Reporting:**
  - `RiskEngine` — evaluates a `Transaction` against any list of `RiskRule` implementations
  - `RiskResult` — immutable report containing the flagged status and list of violated rules

## How to Run

1. Clone the repository:
   ```bash
   git clone [https://github.com/tammieemk/payment-risk-engine.git](https://github.com/tammieemk/payment-risk-engine.git)
   ```
2. Open the project in IntelliJ IDEA/ preferred IDE.
3. Run `Main.java`.

## Sample Output

```text
Flagged: false
Violated rules: []
```

## Planned Improvements

- [ ] Add an interactive CLI / web UI for testing live transactions
- [ ] Add `DailyLimitRule` to validate against merchant-specific daily limits
- [ ] Add JUnit unit tests for rule edge cases