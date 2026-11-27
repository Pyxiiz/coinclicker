package coinclicker.model;

public abstract class Upgrade {
    private final UpgradeSpec spec;  
    private int level;

    protected Upgrade(UpgradeSpec spec) {
        if (spec == null) throw new IllegalArgumentException("spec must not be null");
        this.spec = spec;
    }

    public final boolean purchase(UpgradeContext context) {
        if (!context.getWallet().trySpend(currentCost())) return false;
        level++;
        applyEffect(context);
        return true;
    }

    protected abstract void applyEffect(UpgradeContext context);

    public long currentCost() { return spec.costStrategy().costFor(spec.baseCost(), level); }
    public String getName()   { return spec.name(); }
    public int getLevel()     { return level; }
}
