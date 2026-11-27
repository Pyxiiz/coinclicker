package coinclicker.factory;

import coinclicker.cost.LinearCost;
import coinclicker.model.AutoClickerUpgrade;
import coinclicker.model.ClickPowerUpgrade;
import coinclicker.model.Upgrade;
import coinclicker.model.UpgradeSpec;
import org.junit.jupiter.api.Test;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RegistryUpgradeFactoryTest {

    private RegistryUpgradeFactory newFactory() {
        RegistryUpgradeFactory factory = new RegistryUpgradeFactory();
        factory.register("click", () -> new ClickPowerUpgrade(new UpgradeSpec("Click", 10, new LinearCost()), 1));
        factory.register("auto",  () -> new AutoClickerUpgrade(new UpgradeSpec("Auto", 50, new LinearCost()), 1));
        return factory;
    }

    @Test void createBuildsTheRegisteredUpgrade() {
        assertInstanceOf(ClickPowerUpgrade.class, newFactory().create("click"));
    }

    @Test void createReturnsAFreshInstanceEachTime() {
        RegistryUpgradeFactory factory = newFactory();
        assertNotSame(factory.create("click"), factory.create("click"));
    }

    @Test void unknownIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> newFactory().create("nope"));
    }

    @Test void createAllKeepsRegistrationOrder() {
        List<Upgrade> all = newFactory().createAll();
        assertEquals(2, all.size());
        assertInstanceOf(ClickPowerUpgrade.class, all.get(0));
        assertInstanceOf(AutoClickerUpgrade.class, all.get(1));
    }
}
