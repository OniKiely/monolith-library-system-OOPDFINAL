package main.java.com.library.strategy;

import java.math.BigDecimal;

public class LateFeeCalculator {
    private LateFeeStrategy strategy;

    public LateFeeCalculator(LateFeeStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(LateFeeStrategy strategy) {
        this.strategy = strategy;
    }

    public BigDecimal calculate(int overdueDays) { return strategy.calculate(overdueDays); }
}
