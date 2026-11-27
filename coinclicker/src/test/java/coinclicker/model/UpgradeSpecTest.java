package coinclicker.model;

import coinclicker.cost.LinearCost;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UpgradeSpecTest {

    @Test void keepsTheValuesItWasGiven() {
        LinearCost cost = new LinearCost();
        UpgradeSpec spec = new UpgradeSpec("Pickaxe", 25, cost);
        assertEquals("Pickaxe", spec.name());
        assertEquals(25, spec.baseCost());
        assertSame(cost, spec.costStrategy());
    }

    @Test void rejectsBlankNameNonPositiveCostAndMissingStrategy() {
        assertThrows(IllegalArgumentException.class, () -> new UpgradeSpec(" ", 10, new LinearCost()));
        assertThrows(IllegalArgumentException.class, () -> new UpgradeSpec(null, 10, new LinearCost()));
        assertThrows(IllegalArgumentException.class, () -> new UpgradeSpec("x", 0, new LinearCost()));
        assertThrows(IllegalArgumentException.class, () -> new UpgradeSpec("x", 10, null));
    }

    @Test void upgradeRejectsMissingSpec() {
        assertThrows(IllegalArgumentException.class, () -> new ClickPowerUpgrade(null, 1));
    }
}
