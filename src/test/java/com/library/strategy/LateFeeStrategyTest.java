package test.java.com.library.strategy;

import main.java.com.library.strategy.PremiumLateFeeStrategy;
import main.java.com.library.strategy.StandardLateFeeStrategy;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LateFeeStrategyTest {
    @Test
    void standardMembersPayFiftyCentsPerOverdueDay() {
        assertEquals(new BigDecimal("2.00"), new StandardLateFeeStrategy().calculate(4));
    }

    @Test
    void premiumMembersPayTwentyFiveCentsPerOverdueDay() {
        assertEquals(new BigDecimal("1.00"), new PremiumLateFeeStrategy().calculate(4));
    }

    @Test
    void negativeOverdueDaysDoNotCreateARefund() {
        assertEquals(BigDecimal.ZERO, new StandardLateFeeStrategy().calculate(-1));
    }
}
