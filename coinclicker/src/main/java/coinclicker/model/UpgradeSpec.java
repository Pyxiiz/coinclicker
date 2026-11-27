package coinclicker.model;

import coinclicker.cost.CostStrategy;

public record UpgradeSpec(String name, long baseCost, CostStrategy costStrategy) {
    public UpgradeSpec {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name must not be blank");
        if (baseCost <= 0) throw new IllegalArgumentException("baseCost must be > 0");
        if (costStrategy == null) throw new IllegalArgumentException("costStrategy must not be null");
    }
}
