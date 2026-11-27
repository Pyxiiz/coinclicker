package coinclicker.model;

public class MultiplierUpgrade extends Upgrade {
    private final double factor;

    public MultiplierUpgrade(UpgradeSpec spec, double factor) {
        super(spec);
        this.factor = factor;
    }

    @Override protected void applyEffect(UpgradeContext context) { context.multiplyBy(factor); }
}
