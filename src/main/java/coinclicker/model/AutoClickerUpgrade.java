package coinclicker.model;

public class AutoClickerUpgrade extends Upgrade {
    private final long bonusPerSecond;

    public AutoClickerUpgrade(UpgradeSpec spec, long bonusPerSecond) {
        super(spec);
        this.bonusPerSecond = bonusPerSecond;
    }

    @Override protected void applyEffect(UpgradeContext c) { c.addCoinsPerSecond(bonusPerSecond); }
}
