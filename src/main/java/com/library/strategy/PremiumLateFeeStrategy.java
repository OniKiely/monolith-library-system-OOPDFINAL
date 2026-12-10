package main.java.com.library.strategy;

import java.math.BigDecimal;

public class PremiumLateFeeStrategy implements LateFeeStrategy {
    private static final BigDecimal DAILY_RATE = new BigDecimal("0.25");

    @Override
    public BigDecimal calculate(int overdueDays) {
        return DAILY_RATE.multiply(BigDecimal.valueOf(Math.max(0, overdueDays)));
    }
}
