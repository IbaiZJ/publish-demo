namespace LendIt.Pricing.Tests;

public class LateFeeTests
{
    [Theory]
    [InlineData(0)]
    [InlineData(14)]
    public void The_first_14_days_are_free(int daysKept)
    {
        Assert.Equal(0m, LateFee.Calculate(daysKept));
    }

    [Theory]
    [InlineData(15, 0.50)]
    [InlineData(20, 3.00)]
    [InlineData(33, 9.50)]
    public void Each_late_day_costs_50_cents(int daysKept, double expected)
    {
        Assert.Equal((decimal)expected, LateFee.Calculate(daysKept));
    }

    [Theory]
    [InlineData(34)]
    [InlineData(100)]
    public void The_fee_is_never_higher_than_10(int daysKept)
    {
        Assert.Equal(10m, LateFee.Calculate(daysKept));
    }
}
