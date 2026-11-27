package coinclicker.model;

import coinclicker.cost.CostStrategy;
import coinclicker.cost.LinearCost;
import org.junit.jupiter.api.Test;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class UpgradeTest {

    private GameState newState() { return new GameState(new CoinWallet()); }

    private static Upgrade click(CostStrategy cost) {
        return new ClickPowerUpgrade(new UpgradeSpec("Stronger Fingers", 10, cost), 1);
    }

    @Test void purchaseDeductsCostAndAppliesEffect() {
        GameState state = newState();
        state.getWallet().add(10);
        Upgrade upgrade = click(new LinearCost());
        assertTrue(upgrade.purchase(state));
        assertEquals(2, state.getCoinsPerClick());
        assertEquals(0, state.getWallet().getBalance());
    }

    @Test void purchaseFailsWithoutEnoughCoinsAndChangesNothing() {
        GameState state = newState();
        Upgrade upgrade = new AutoClickerUpgrade(new UpgradeSpec("Auto Miner", 50, new LinearCost()), 1);
        assertFalse(upgrade.purchase(state));
        assertEquals(0, state.getCoinsPerSecond());
        assertEquals(0, upgrade.getLevel());
    }

    @Test void costRisesAfterEachPurchase() {
        GameState state = newState();
        state.getWallet().add(100);
        Upgrade upgrade = click(new LinearCost());
        assertEquals(10, upgrade.currentCost());
        upgrade.purchase(state);
        assertEquals(20, upgrade.currentCost());
        assertEquals(1, upgrade.getLevel());
    }

    @Test void injectedCostStrategyDecidesThePrice() {
        CostStrategy flat = (base, level) -> 7;     // stub strategy
        Upgrade upgrade = click(flat);
        assertEquals(7, upgrade.currentCost());
    }

    @Test void eachSubclassAppliesItsOwnEffect() {   // polymorphism
        GameState state = newState();
        state.getWallet().add(1000);
        CostStrategy cost = new LinearCost();
        List<Upgrade> all = List.of(
                click(cost),
                new AutoClickerUpgrade(new UpgradeSpec("Auto Miner", 50, cost), 1),
                new MultiplierUpgrade(new UpgradeSpec("Golden Touch", 500, cost), 1.5));
        all.forEach(upgrade -> upgrade.purchase(state));
        assertEquals(2, state.getCoinsPerClick());
        assertEquals(1, state.getCoinsPerSecond());
        assertEquals(1.5, state.getMultiplier(), 0.0001);
    }

    @Test void nameAndEffectSizeComeFromInjectedValues() {
        GameState state = newState();
        state.getWallet().add(100);
        Upgrade upgrade = new ClickPowerUpgrade(new UpgradeSpec("Mega Fingers", 20, new LinearCost()), 5);
        assertEquals("Mega Fingers", upgrade.getName());
        assertEquals(20, upgrade.currentCost());
        upgrade.purchase(state);
        assertEquals(6, state.getCoinsPerClick());   // 1 + 5
    }

    @Test void upgradeOnlyNeedsTheNarrowUpgradeContext() {
        long[] perClick = {0};
        Wallet rich = new CoinWallet();
        rich.add(100);
        UpgradeContext ctx = new UpgradeContext() {      // not a GameState
            public Wallet getWallet() { return rich; }
            public void addCoinsPerClick(long amount) { perClick[0] += amount; }
            public void addCoinsPerSecond(long amount) { }
            public void multiplyBy(double factor) { }
        };
        assertTrue(click(new LinearCost()).purchase(ctx));
        assertEquals(1, perClick[0]);
        assertEquals(90, rich.getBalance());
    }
}
