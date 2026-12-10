package main.java.com.library.strategy;

import java.math.BigDecimal;

public class StandardLateFeeStrategy implements LateFeeStrategy {
    private static final BigDecimal DAILY_RATE = new BigDecimal("0.50");

    @Override
    public BigDecimal calculate(int overdueDays) {
        return DAILY_RATE.multiply(BigDecimal.valueOf(Math.max(0, overdueDays)));
    }
}
