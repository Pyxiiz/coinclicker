package coinclicker.cost;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountedCostTest {

    @Test void discountScalesTheWrappedCost() {
        CostStrategy strategy = new DiscountedCost(new LinearCost(), 0.5);
        assertEquals(5, strategy.costFor(10, 0));    // 10 * 0.5
        assertEquals(15, strategy.costFor(10, 2));   // 30 * 0.5
    }

    @Test void factorOfOneChangesNothing() {
        CostStrategy plain = new ExponentialCost(2.0);
        CostStrategy wrapped = new DiscountedCost(plain, 1.0);
        assertEquals(plain.costFor(10, 3), wrapped.costFor(10, 3));
    }

    @Test void decoratorsStack() {
        CostStrategy strategy = new DiscountedCost(new DiscountedCost(new LinearCost(), 0.5), 0.5);
        assertEquals(25, strategy.costFor(100, 0));  // 100 * 0.5 * 0.5
    }

    @Test void surchargeAboveOneIsAllowed() {
        CostStrategy strategy = new DiscountedCost(new LinearCost(), 2.0);
        assertEquals(20, strategy.costFor(10, 0));
    }

    @Test void rejectsNonPositiveFactorAndNullInner() {
        assertThrows(IllegalArgumentException.class, () -> new DiscountedCost(new LinearCost(), 0));
        assertThrows(IllegalArgumentException.class, () -> new DiscountedCost(null, 0.5));
    }
}
