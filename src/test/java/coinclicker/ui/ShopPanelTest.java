package coinclicker.ui;

import coinclicker.cost.LinearCost;
import coinclicker.model.ClickPowerUpgrade;
import coinclicker.model.Upgrade;
import coinclicker.model.UpgradeSpec;
import org.junit.jupiter.api.Test;

import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.Component;
import java.awt.Container;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ShopPanelTest {

    private final Upgrade upgrade =
            new ClickPowerUpgrade(new UpgradeSpec("Stronger Fingers", 10, new LinearCost()), 1);

    private static <ComponentType extends Component> ComponentType find(Container root, Class<ComponentType> type) {
        for (Component component : root.getComponents()) {
            if (type.isInstance(component)) return type.cast(component);
            if (component instanceof Container inner) {
                ComponentType found = find(inner, type);
                if (found != null) return found;
            }
        }
        return null;
    }

    @Test void showsNameLevelAndPrice() {
        ShopPanel shop = new ShopPanel(new FakeGame(), List.of(upgrade));
        String text = find(shop, JLabel.class).getText();
        assertTrue(text.contains("Stronger Fingers"));
        assertTrue(text.contains("Lv 0"));
        assertTrue(text.contains("10"));
    }

    @Test void buyButtonCallsBuyOnTheGameInterface() {
        FakeGame game = new FakeGame();
        game.affordable = true;
        ShopPanel shop = new ShopPanel(game, List.of(upgrade));
        find(shop, JButton.class).doClick();
        assertEquals(List.of(upgrade), game.bought);
    }

    @Test void buttonEnabledStateFollowsAffordability() {
        FakeGame game = new FakeGame();
        ShopPanel shop = new ShopPanel(game, List.of(upgrade));
        JButton buy = find(shop, JButton.class);
        assertFalse(buy.isEnabled());
        game.affordable = true;
        shop.onCoinsChanged(10);       // the game notifies its observers
        assertTrue(buy.isEnabled());
    }
}
