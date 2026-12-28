package hr.lendit.pricing;

import java.math.BigDecimal;

public final class LateFee {

    private static final int FREE_DAYS = 14;
    private static final BigDecimal FEE_PER_DAY = new BigDecimal("0.50");
    private static final BigDecimal MAXIMUM_FEE = new BigDecimal("10.00");

    private LateFee() {
    }

    public static BigDecimal calculate(int daysKept) {
        int daysLate = daysKept - FREE_DAYS;
        if (daysLate <= 0) {
            return BigDecimal.ZERO;
        }
        return FEE_PER_DAY.multiply(BigDecimal.valueOf(daysLate)).min(MAXIMUM_FEE);
    }
}
