# LendIt.Pricing

Calculates the late fee of LendIt: 0.50 per day after 14 days, up to 10.00.

```csharp
using LendIt.Pricing;

decimal fee = LateFee.Calculate(20); // 3.00
```
