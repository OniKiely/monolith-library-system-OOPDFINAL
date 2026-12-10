package main.java.com.library.strategy;

import java.math.BigDecimal;

public interface LateFeeStrategy {
    BigDecimal calculate(int overdueDays);
}
