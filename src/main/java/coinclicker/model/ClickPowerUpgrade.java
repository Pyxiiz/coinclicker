package coinclicker.model;

public class ClickPowerUpgrade extends Upgrade {
    private final long bonusPerClick;

    public ClickPowerUpgrade(UpgradeSpec spec, long bonusPerClick) {
        super(spec);
        this.bonusPerClick = bonusPerClick;
    }

    @Override protected void applyEffect(UpgradeContext c) { c.addCoinsPerClick(bonusPerClick); }
}
