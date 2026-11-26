package coinclicker.cost;

/**
 * Decorator: wraps any CostStrategy and scales the price it returns.
 * It is a CostStrategy itself, so it can be injected anywhere one is expected and stacked.
 */
public class DiscountedCost implements CostStrategy {
    private final CostStrategy inner;
    private final double factor;

    public DiscountedCost(CostStrategy inner, double factor) {
        if (inner == null) throw new IllegalArgumentException("inner must not be null");
        if (factor <= 0) throw new IllegalArgumentException("factor must be > 0");
        this.inner = inner;
        this.factor = factor;
    }

    @Override
    public long costFor(long baseCost, int level) {
        return Math.round(inner.costFor(baseCost, level) * factor);
    }
}
