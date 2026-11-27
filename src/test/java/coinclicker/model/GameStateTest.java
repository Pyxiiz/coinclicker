package coinclicker.model;

import coinclicker.cost.LinearCost;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {

    private GameState newState() { return new GameState(new CoinWallet()); }

    @Test void clickAddsCoins() {
        GameState state = newState();
        state.click();
        assertEquals(1, state.getWallet().getBalance());
    }

    @Test void tickGivesPassiveIncome() {
        GameState state = newState();
        state.addCoinsPerSecond(3);
        state.tick();
        assertEquals(3, state.getWallet().getBalance());
    }

    @Test void multiplierAffectsClickIncome() {
        GameState state = newState();
        state.multiplyBy(2.0);
        state.click();
        assertEquals(2, state.getWallet().getBalance());
    }

    @Test void listenerIsNotifiedOnClick() {
        GameState state = newState();
        long[] seen = {-1};
        state.addListener(new GameListener() {
            public void onCoinsChanged(long coins) { seen[0] = coins; }
            public void onUpgradePurchased(Upgrade upgrade) { }
        });
        state.click();
        assertEquals(1, seen[0]);
    }

    @Test void removedListenerIsNotNotified() {
        GameState state = newState();
        boolean[] called = {false};
        GameListener listener = new GameListener() {
            public void onCoinsChanged(long coins) { called[0] = true; }
            public void onUpgradePurchased(Upgrade upgrade) { }
        };
        state.addListener(listener);
        state.removeListener(listener);
        state.click();
        assertFalse(called[0]);
    }

    @Test void buyNotifiesCoinsBeforePurchase() {
        GameState state = newState();
        state.getWallet().add(10);
        List<String> events = new ArrayList<>();
        state.addListener(new GameListener() {
            public void onCoinsChanged(long coins) { events.add("coins"); }
            public void onUpgradePurchased(Upgrade upgrade) { events.add("purchased"); }
        });
        state.buy(new ClickPowerUpgrade(new UpgradeSpec("Stronger Fingers", 10, new LinearCost()), 1));
        assertEquals(List.of("coins", "purchased"), events);
    }

    @Test void canAffordReflectsBalance() {
        GameState state = newState();
        Upgrade upgrade = new ClickPowerUpgrade(new UpgradeSpec("Stronger Fingers", 10, new LinearCost()), 1);
        assertFalse(state.canAfford(upgrade));
        state.getWallet().add(10);
        assertTrue(state.canAfford(upgrade));
    }
}
