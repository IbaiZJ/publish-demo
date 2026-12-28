package hr.lendit.pricing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LateFeeTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 14})
    void theFirst14DaysAreFree(int daysKept) {
        assertFee("0", daysKept);
    }

    @ParameterizedTest
    @CsvSource({"15, 0.50", "20, 3.00", "33, 9.50"})
    void eachLateDayCosts50Cents(int daysKept, String expected) {
        assertFee(expected, daysKept);
    }

    @ParameterizedTest
    @ValueSource(ints = {34, 100})
    void theFeeIsNeverHigherThan10(int daysKept) {
        assertFee("10.00", daysKept);
    }

    /** equals() of BigDecimal also compares the number of decimals, so 0 and 0.00 would be different. */
    private static void assertFee(String expected, int daysKept) {
        BigDecimal fee = LateFee.calculate(daysKept);
        assertEquals(0, new BigDecimal(expected).compareTo(fee), () -> "expected " + expected + " but was " + fee);
    }
}
